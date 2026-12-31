package androidx.compose.ui.semantics;
/* compiled from: SemanticsProperties.kt */
@kotlin.Metadata(d1 = {"\u0000ô\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a!\u0010\u009d\u0001\u001a\n\u0012\u0005\u0012\u0003H\u009f\u00010\u009e\u0001\"\u0005\b\u0000\u0010\u009f\u00012\u0007\u0010 \u0001\u001a\u00020\u0019H\u0000\u001aD\u0010\u009d\u0001\u001a\n\u0012\u0005\u0012\u0003H\u009f\u00010\u009e\u0001\"\u0005\b\u0000\u0010\u009f\u00012\u0007\u0010 \u0001\u001a\u00020\u00192!\u0010¡\u0001\u001a\u001c\u0012\u0007\u0012\u0005\u0018\u0001H\u009f\u0001\u0012\u0005\u0012\u0003H\u009f\u0001\u0012\u0007\u0012\u0005\u0018\u0001H\u009f\u00010¢\u0001H\u0000\u001a4\u0010£\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u0003H\u009f\u00010¤\u00010\u009e\u0001\"\u0010\b\u0000\u0010\u009f\u0001*\t\u0012\u0004\u0012\u0002050¥\u00012\u0007\u0010 \u0001\u001a\u00020\u0019H\u0082\b\u001a\u0017\u0010¦\u0001\u001a\u0003H\u009f\u0001\"\u0005\b\u0000\u0010\u009f\u0001H\u0002¢\u0006\u0003\u0010§\u0001\u001a+\u0010¨\u0001\u001a\u00030©\u0001*\u00020\u00032\u000b\b\u0002\u0010ª\u0001\u001a\u0004\u0018\u00010\u00192\u0010\u0010«\u0001\u001a\u000b\u0012\u0004\u0012\u000205\u0018\u00010¬\u0001\u001a+\u0010\u00ad\u0001\u001a\u00030©\u0001*\u00020\u00032\u000b\b\u0002\u0010ª\u0001\u001a\u0004\u0018\u00010\u00192\u0010\u0010«\u0001\u001a\u000b\u0012\u0004\u0012\u000205\u0018\u00010¬\u0001\u001a+\u0010®\u0001\u001a\u00030©\u0001*\u00020\u00032\u000b\b\u0002\u0010ª\u0001\u001a\u0004\u0018\u00010\u00192\u0010\u0010«\u0001\u001a\u000b\u0012\u0004\u0012\u000205\u0018\u00010¬\u0001\u001a+\u0010¯\u0001\u001a\u00030©\u0001*\u00020\u00032\u000b\b\u0002\u0010ª\u0001\u001a\u0004\u0018\u00010\u00192\u0010\u0010«\u0001\u001a\u000b\u0012\u0004\u0012\u000205\u0018\u00010¬\u0001\u001a\f\u0010°\u0001\u001a\u00030©\u0001*\u00020\u0003\u001a\f\u0010±\u0001\u001a\u00030©\u0001*\u00020\u0003\u001a+\u0010²\u0001\u001a\u00030©\u0001*\u00020\u00032\u000b\b\u0002\u0010ª\u0001\u001a\u0004\u0018\u00010\u00192\u0010\u0010«\u0001\u001a\u000b\u0012\u0004\u0012\u000205\u0018\u00010¬\u0001\u001a\u0015\u0010³\u0001\u001a\u00030©\u0001*\u00020\u00032\u0007\u0010´\u0001\u001a\u00020\u0019\u001a+\u0010µ\u0001\u001a\u00030©\u0001*\u00020\u00032\u000b\b\u0002\u0010ª\u0001\u001a\u0004\u0018\u00010\u00192\u0010\u0010«\u0001\u001a\u000b\u0012\u0004\u0012\u000205\u0018\u00010¬\u0001\u001a,\u0010¶\u0001\u001a\u00030©\u0001*\u00020\u00032\u000b\b\u0002\u0010ª\u0001\u001a\u0004\u0018\u00010\u00192\u0011\u0010«\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0092\u00010¬\u0001\u001a9\u0010·\u0001\u001a\u00030©\u0001*\u00020\u00032\u000b\b\u0002\u0010ª\u0001\u001a\u0004\u0018\u00010\u00192\u001e\u0010«\u0001\u001a\u0019\u0012\f\u0012\n\u0012\u0005\u0012\u00030º\u00010¹\u0001\u0012\u0004\u0012\u000205\u0018\u00010¸\u0001\u001a\f\u0010»\u0001\u001a\u00030©\u0001*\u00020\u0003\u001a#\u0010¼\u0001\u001a\u00030©\u0001*\u00020\u00032\u0015\u0010½\u0001\u001a\u0010\u0012\u0005\u0012\u00030¾\u0001\u0012\u0004\u0012\u00020\\0¸\u0001\u001a1\u0010¿\u0001\u001a\u00030©\u0001*\u00020\u00032\u000b\b\u0002\u0010ª\u0001\u001a\u0004\u0018\u00010\u00192\u0016\u0010«\u0001\u001a\u0011\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u000205\u0018\u00010¸\u0001\u001a\u000e\u0010À\u0001\u001a\u00030©\u0001*\u00020\u0003H\u0007\u001a3\u0010Á\u0001\u001a\u00030©\u0001*\u00020\u00032\u000b\b\u0002\u0010ª\u0001\u001a\u0004\u0018\u00010\u00192\u0016\u0010«\u0001\u001a\u0011\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u000205\u0018\u00010¸\u0001H\u0000\u001a+\u0010Â\u0001\u001a\u00030©\u0001*\u00020\u00032\u000b\b\u0002\u0010ª\u0001\u001a\u0004\u0018\u00010\u00192\u0010\u0010«\u0001\u001a\u000b\u0012\u0004\u0012\u000205\u0018\u00010¬\u0001\u001a@\u0010Ã\u0001\u001a\u00030©\u0001*\u00020\u00032\u0007\u0010Ä\u0001\u001a\u00020C2\u000b\b\u0002\u0010ª\u0001\u001a\u0004\u0018\u00010\u00192\u0010\u0010«\u0001\u001a\u000b\u0012\u0004\u0012\u000205\u0018\u00010¬\u0001ø\u0001\u0000¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001\u001a+\u0010Ç\u0001\u001a\u00030©\u0001*\u00020\u00032\u000b\b\u0002\u0010ª\u0001\u001a\u0004\u0018\u00010\u00192\u0010\u0010«\u0001\u001a\u000b\u0012\u0004\u0012\u000205\u0018\u00010¬\u0001\u001a+\u0010È\u0001\u001a\u00030©\u0001*\u00020\u00032\u000b\b\u0002\u0010ª\u0001\u001a\u0004\u0018\u00010\u00192\u0010\u0010«\u0001\u001a\u000b\u0012\u0004\u0012\u000205\u0018\u00010¬\u0001\u001a+\u0010É\u0001\u001a\u00030©\u0001*\u00020\u00032\u000b\b\u0002\u0010ª\u0001\u001a\u0004\u0018\u00010\u00192\u0010\u0010«\u0001\u001a\u000b\u0012\u0004\u0012\u000205\u0018\u00010¬\u0001\u001a+\u0010Ê\u0001\u001a\u00030©\u0001*\u00020\u00032\u000b\b\u0002\u0010ª\u0001\u001a\u0004\u0018\u00010\u00192\u0010\u0010«\u0001\u001a\u000b\u0012\u0004\u0012\u000205\u0018\u00010¬\u0001\u001a+\u0010Ë\u0001\u001a\u00030©\u0001*\u00020\u00032\u000b\b\u0002\u0010ª\u0001\u001a\u0004\u0018\u00010\u00192\u0010\u0010«\u0001\u001a\u000b\u0012\u0004\u0012\u000205\u0018\u00010¬\u0001\u001a\f\u0010Ì\u0001\u001a\u00030©\u0001*\u00020\u0003\u001a+\u0010Í\u0001\u001a\u00030©\u0001*\u00020\u00032\u000b\b\u0002\u0010ª\u0001\u001a\u0004\u0018\u00010\u00192\u0010\u0010«\u0001\u001a\u000b\u0012\u0004\u0012\u000205\u0018\u00010¬\u0001\u001a-\u0010Î\u0001\u001a\u00030©\u0001*\u00020\u00032\u000b\b\u0002\u0010ª\u0001\u001a\u0004\u0018\u00010\u00192\u0010\u0010«\u0001\u001a\u000b\u0012\u0004\u0012\u000205\u0018\u00010¬\u0001H\u0007\u001a\f\u0010Ï\u0001\u001a\u00030©\u0001*\u00020\u0003\u001a+\u0010Ð\u0001\u001a\u00030©\u0001*\u00020\u00032\u000b\b\u0002\u0010ª\u0001\u001a\u0004\u0018\u00010\u00192\u0010\u0010«\u0001\u001a\u000b\u0012\u0004\u0012\u000205\u0018\u00010¬\u0001\u001a]\u0010Ñ\u0001\u001a\u00030©\u0001*\u00020\u00032\u000b\b\u0002\u0010ª\u0001\u001a\u0004\u0018\u00010\u00192B\u0010«\u0001\u001a=\u0012\u0017\u0012\u00150\u0092\u0001¢\u0006\u000f\bÒ\u0001\u0012\n\b \u0001\u0012\u0005\b\b(Ó\u0001\u0012\u0017\u0012\u00150\u0092\u0001¢\u0006\u000f\bÒ\u0001\u0012\n\b \u0001\u0012\u0005\b\b(Ô\u0001\u0012\u0004\u0012\u000205\u0018\u00010¢\u0001\u001aN\u0010Õ\u0001\u001a\u00030©\u0001*\u00020\u00032:\u0010«\u0001\u001a5\b\u0001\u0012\u0017\u0012\u00150Ö\u0001¢\u0006\u000f\bÒ\u0001\u0012\n\b \u0001\u0012\u0005\b\b(×\u0001\u0012\f\u0012\n\u0012\u0005\u0012\u00030Ö\u00010Ø\u0001\u0012\u0007\u0012\u0005\u0018\u00010¾\u00010¢\u0001¢\u0006\u0003\u0010Ù\u0001\u001a/\u0010Ú\u0001\u001a\u00030©\u0001*\u00020\u00032\u000b\b\u0002\u0010ª\u0001\u001a\u0004\u0018\u00010\u00192\u0014\u0010«\u0001\u001a\u000f\u0012\u0004\u0012\u00020\\\u0012\u0004\u0012\u0002050¸\u0001\u001a\f\u0010Û\u0001\u001a\u00030©\u0001*\u00020\u0003\u001a2\u0010Ü\u0001\u001a\u00030©\u0001*\u00020\u00032\u000b\b\u0002\u0010ª\u0001\u001a\u0004\u0018\u00010\u00192\u0017\u0010«\u0001\u001a\u0012\u0012\u0005\u0012\u00030\u0092\u0001\u0012\u0004\u0012\u000205\u0018\u00010¸\u0001\u001as\u0010Ý\u0001\u001a\u00030©\u0001*\u00020\u00032\u000b\b\u0002\u0010ª\u0001\u001a\u0004\u0018\u00010\u00192X\u0010«\u0001\u001aS\u0012\u0016\u0012\u00140\\¢\u0006\u000f\bÒ\u0001\u0012\n\b \u0001\u0012\u0005\b\b(ß\u0001\u0012\u0016\u0012\u00140\\¢\u0006\u000f\bÒ\u0001\u0012\n\b \u0001\u0012\u0005\b\b(à\u0001\u0012\u0016\u0012\u001405¢\u0006\u000f\bÒ\u0001\u0012\n\b \u0001\u0012\u0005\b\b(á\u0001\u0012\u0004\u0012\u000205\u0018\u00010Þ\u0001\u001a0\u0010\u007f\u001a\u00030©\u0001*\u00020\u00032\u000b\b\u0002\u0010ª\u0001\u001a\u0004\u0018\u00010\u00192\u0016\u0010«\u0001\u001a\u0011\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u000205\u0018\u00010¸\u0001\u001a1\u0010\u008a\u0001\u001a\u00030©\u0001*\u00020\u00032\u000b\b\u0002\u0010ª\u0001\u001a\u0004\u0018\u00010\u00192\u0016\u0010«\u0001\u001a\u0011\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u000205\u0018\u00010¸\u0001\u001a1\u0010â\u0001\u001a\u00030©\u0001*\u00020\u00032\u000b\b\u0002\u0010ª\u0001\u001a\u0004\u0018\u00010\u00192\u0016\u0010«\u0001\u001a\u0011\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u000205\u0018\u00010¸\u0001\"/\u0010\u0002\u001a\u00020\u0001*\u00020\u00032\u0006\u0010\u0000\u001a\u00020\u00018F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t*\u0004\b\u0004\u0010\u0005\"/\u0010\u000b\u001a\u00020\n*\u00020\u00032\u0006\u0010\u0000\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010*\u0004\b\f\u0010\u0005\"/\u0010\u0012\u001a\u00020\u0011*\u00020\u00032\u0006\u0010\u0000\u001a\u00020\u00118@@@X\u0080\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017*\u0004\b\u0013\u0010\u0005\"(\u0010\u001a\u001a\u00020\u0019*\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00198F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e\"/\u0010 \u001a\u00020\u001f*\u00020\u00032\u0006\u0010\u0000\u001a\u00020\u001f8@@@X\u0080\u008e\u0002¢\u0006\u0012\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%*\u0004\b!\u0010\u0005\";\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&*\u00020\u00032\f\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020'0&8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-*\u0004\b)\u0010\u0005\"/\u0010/\u001a\u00020.*\u00020\u00032\u0006\u0010\u0000\u001a\u00020.8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\b1\u00102\"\u0004\b3\u00104*\u0004\b0\u0010\u0005\"/\u00106\u001a\u000205*\u00020\u00032\u0006\u0010\u0000\u001a\u0002058F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\b8\u00109\"\u0004\b:\u0010;*\u0004\b7\u0010\u0005\"/\u0010=\u001a\u00020<*\u00020\u00032\u0006\u0010\u0000\u001a\u00020<8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\b?\u0010@\"\u0004\bA\u0010B*\u0004\b>\u0010\u0005\"5\u0010D\u001a\u00020C*\u00020\u00032\u0006\u0010\u0000\u001a\u00020C8G@GX\u0087\u008e\u0002¢\u0006\u0018\u0012\u0004\bE\u0010F\u001a\u0004\bH\u0010\u0015\"\u0004\bI\u0010\u0017*\u0004\bG\u0010\u0005\"5\u0010J\u001a\u000205*\u00020\u00032\u0006\u0010\u0000\u001a\u0002058F@FX\u0087\u008e\u0002¢\u0006\u0018\u0012\u0004\bK\u0010F\u001a\u0004\bJ\u00109\"\u0004\bM\u0010;*\u0004\bL\u0010\u0005\"/\u0010N\u001a\u000205*\u00020\u00032\u0006\u0010\u0000\u001a\u0002058F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bN\u00109\"\u0004\bP\u0010;*\u0004\bO\u0010\u0005\"/\u0010Q\u001a\u000205*\u00020\u00032\u0006\u0010\u0000\u001a\u0002058F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bQ\u00109\"\u0004\bS\u0010;*\u0004\bR\u0010\u0005\"/\u0010T\u001a\u000205*\u00020\u00032\u0006\u0010\u0000\u001a\u0002058F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bT\u00109\"\u0004\bV\u0010;*\u0004\bU\u0010\u0005\"/\u0010X\u001a\u00020W*\u00020\u00032\u0006\u0010\u0000\u001a\u00020W8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bZ\u0010\u0015\"\u0004\b[\u0010\u0017*\u0004\bY\u0010\u0005\"/\u0010]\u001a\u00020\\*\u00020\u00032\u0006\u0010\u0000\u001a\u00020\\8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\b_\u0010\u0015\"\u0004\b`\u0010\u0017*\u0004\b^\u0010\u0005\"/\u0010a\u001a\u00020\u0019*\u00020\u00032\u0006\u0010\u0000\u001a\u00020\u00198F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bc\u0010\u001c\"\u0004\bd\u0010\u001e*\u0004\bb\u0010\u0005\"/\u0010f\u001a\u00020e*\u00020\u00032\u0006\u0010\u0000\u001a\u00020e8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bh\u0010i\"\u0004\bj\u0010k*\u0004\bg\u0010\u0005\"/\u0010m\u001a\u00020l*\u00020\u00032\u0006\u0010\u0000\u001a\u00020l8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bo\u0010\u0015\"\u0004\bp\u0010\u0017*\u0004\bn\u0010\u0005\"/\u0010q\u001a\u000205*\u00020\u00032\u0006\u0010\u0000\u001a\u0002058F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bs\u00109\"\u0004\bt\u0010;*\u0004\br\u0010\u0005\"/\u0010u\u001a\u00020\u0019*\u00020\u00032\u0006\u0010\u0000\u001a\u00020\u00198F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bw\u0010\u001c\"\u0004\bx\u0010\u001e*\u0004\bv\u0010\u0005\"/\u0010y\u001a\u00020\u0019*\u00020\u00032\u0006\u0010\u0000\u001a\u00020\u00198F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\b{\u0010\u001c\"\u0004\b|\u0010\u001e*\u0004\bz\u0010\u0005\"(\u0010}\u001a\u00020.*\u00020\u00032\u0006\u0010\u0018\u001a\u00020.8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b~\u00102\"\u0004\b\u007f\u00104\"7\u0010\u0081\u0001\u001a\u00030\u0080\u0001*\u00020\u00032\u0007\u0010\u0000\u001a\u00030\u0080\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001*\u0005\b\u0082\u0001\u0010\u0005\"3\u0010\u0087\u0001\u001a\u00020.*\u00020\u00032\u0006\u0010\u0000\u001a\u00020.8F@FX\u0086\u008e\u0002¢\u0006\u0015\u001a\u0005\b\u0089\u0001\u00102\"\u0005\b\u008a\u0001\u00104*\u0005\b\u0088\u0001\u0010\u0005\"7\u0010\u008c\u0001\u001a\u00030\u008b\u0001*\u00020\u00032\u0007\u0010\u0000\u001a\u00030\u008b\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001*\u0005\b\u008d\u0001\u0010\u0005\"7\u0010\u0093\u0001\u001a\u00030\u0092\u0001*\u00020\u00032\u0007\u0010\u0000\u001a\u00030\u0092\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001*\u0005\b\u0094\u0001\u0010\u0005\"3\u0010\u0099\u0001\u001a\u00020<*\u00020\u00032\u0006\u0010\u0000\u001a\u00020<8F@FX\u0086\u008e\u0002¢\u0006\u0015\u001a\u0005\b\u009b\u0001\u0010@\"\u0005\b\u009c\u0001\u0010B*\u0005\b\u009a\u0001\u0010\u0005\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006ã\u0001"}, d2 = {"<set-?>", "Landroidx/compose/ui/semantics/CollectionInfo;", "collectionInfo", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "getCollectionInfo$delegate", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/Object;", "getCollectionInfo", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionInfo;", "setCollectionInfo", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Landroidx/compose/ui/semantics/CollectionInfo;)V", "Landroidx/compose/ui/semantics/CollectionItemInfo;", "collectionItemInfo", "getCollectionItemInfo$delegate", "getCollectionItemInfo", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionItemInfo;", "setCollectionItemInfo", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Landroidx/compose/ui/semantics/CollectionItemInfo;)V", "Landroidx/compose/ui/autofill/ContentDataType;", "contentDataType", "getContentDataType$delegate", "getContentDataType", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", "setContentDataType-NTL_tik", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;I)V", "value", "", "contentDescription", "getContentDescription", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", "setContentDescription", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Ljava/lang/String;)V", "Landroidx/compose/ui/autofill/ContentType;", "contentType", "getContentType$delegate", "getContentType", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/autofill/ContentType;", "setContentType", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Landroidx/compose/ui/autofill/ContentType;)V", "", "Landroidx/compose/ui/semantics/CustomAccessibilityAction;", "customActions", "getCustomActions$delegate", "getCustomActions", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/util/List;", "setCustomActions", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Ljava/util/List;)V", "Landroidx/compose/ui/text/AnnotatedString;", "editableText", "getEditableText$delegate", "getEditableText", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", "setEditableText", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Landroidx/compose/ui/text/AnnotatedString;)V", "", "focused", "getFocused$delegate", "getFocused", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", "setFocused", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Z)V", "Landroidx/compose/ui/semantics/ScrollAxisRange;", "horizontalScrollAxisRange", "getHorizontalScrollAxisRange$delegate", "getHorizontalScrollAxisRange", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;", "setHorizontalScrollAxisRange", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Landroidx/compose/ui/semantics/ScrollAxisRange;)V", "Landroidx/compose/ui/text/input/ImeAction;", "imeAction", "getImeAction$annotations", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)V", "getImeAction$delegate", "getImeAction", "setImeAction-4L7nppU", "isContainer", "isContainer$annotations", "isContainer$delegate", "setContainer", "isEditable", "isEditable$delegate", "setEditable", "isShowingTextSubstitution", "isShowingTextSubstitution$delegate", "setShowingTextSubstitution", "isTraversalGroup", "isTraversalGroup$delegate", "setTraversalGroup", "Landroidx/compose/ui/semantics/LiveRegionMode;", "liveRegion", "getLiveRegion$delegate", "getLiveRegion", "setLiveRegion-hR3wRGc", "", "maxTextLength", "getMaxTextLength$delegate", "getMaxTextLength", "setMaxTextLength", "paneTitle", "getPaneTitle$delegate", "getPaneTitle", "setPaneTitle", "Landroidx/compose/ui/semantics/ProgressBarRangeInfo;", "progressBarRangeInfo", "getProgressBarRangeInfo$delegate", "getProgressBarRangeInfo", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ProgressBarRangeInfo;", "setProgressBarRangeInfo", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Landroidx/compose/ui/semantics/ProgressBarRangeInfo;)V", "Landroidx/compose/ui/semantics/Role;", "role", "getRole$delegate", "getRole", "setRole-kuIjeqM", "selected", "getSelected$delegate", "getSelected", "setSelected", "stateDescription", "getStateDescription$delegate", "getStateDescription", "setStateDescription", "testTag", "getTestTag$delegate", "getTestTag", "setTestTag", "text", "getText", "setText", "Landroidx/compose/ui/text/TextRange;", "textSelectionRange", "getTextSelectionRange$delegate", "getTextSelectionRange", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)J", "setTextSelectionRange-FDrldGo", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;J)V", "textSubstitution", "getTextSubstitution$delegate", "getTextSubstitution", "setTextSubstitution", "Landroidx/compose/ui/state/ToggleableState;", "toggleableState", "getToggleableState$delegate", "getToggleableState", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/state/ToggleableState;", "setToggleableState", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Landroidx/compose/ui/state/ToggleableState;)V", "", "traversalIndex", "getTraversalIndex$delegate", "getTraversalIndex", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)F", "setTraversalIndex", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;F)V", "verticalScrollAxisRange", "getVerticalScrollAxisRange$delegate", "getVerticalScrollAxisRange", "setVerticalScrollAxisRange", "AccessibilityKey", "Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "T", "name", "mergePolicy", "Lkotlin/Function2;", "ActionPropertyKey", "Landroidx/compose/ui/semantics/AccessibilityAction;", "Lkotlin/Function;", "throwSemanticsGetNotSupported", "()Ljava/lang/Object;", "clearTextSubstitution", "", "label", "action", "Lkotlin/Function0;", "collapse", "copyText", "cutText", "dialog", "disabled", "dismiss", "error", "description", "expand", "getScrollViewportLength", "getTextLayoutResult", "Lkotlin/Function1;", "", "Landroidx/compose/ui/text/TextLayoutResult;", "heading", "indexForKey", "mapping", "", "insertTextAtCursor", "invisibleToUser", "onAutofillText", "onClick", "onImeAction", "imeActionType", "onImeAction-9UiTYpY", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;ILjava/lang/String;Lkotlin/jvm/functions/Function0;)V", "onLongClick", "pageDown", "pageLeft", "pageRight", "pageUp", "password", "pasteText", "performImeAction", "popup", "requestFocus", "scrollBy", "Lkotlin/ParameterName;", "x", "y", "scrollByOffset", "Landroidx/compose/ui/geometry/Offset;", "offset", "Lkotlin/coroutines/Continuation;", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Lkotlin/jvm/functions/Function2;)V", "scrollToIndex", "selectableGroup", "setProgress", "setSelection", "Lkotlin/Function3;", "startIndex", "endIndex", "relativeToOriginalText", "showTextSubstitution", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SemanticsPropertiesKt {
    static final /* synthetic */ kotlin.reflect.KProperty<java.lang.Object>[] $$delegatedProperties = null;

    static {
            r0 = 26
            kotlin.reflect.KProperty[] r0 = new kotlin.reflect.KProperty[r0]
            kotlin.jvm.internal.MutablePropertyReference1Impl r1 = new kotlin.jvm.internal.MutablePropertyReference1Impl
            java.lang.Class<androidx.compose.ui.semantics.SemanticsPropertiesKt> r2 = androidx.compose.ui.semantics.SemanticsPropertiesKt.class
            java.lang.String r3 = "stateDescription"
            java.lang.String r4 = "getStateDescription(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;"
            r5 = 1
            r1.<init>(r2, r3, r4, r5)
            kotlin.jvm.internal.MutablePropertyReference1 r1 = (kotlin.jvm.internal.MutablePropertyReference1) r1
            kotlin.reflect.KMutableProperty1 r1 = kotlin.jvm.internal.Reflection.mutableProperty1(r1)
            r3 = 0
            r0[r3] = r1
            kotlin.jvm.internal.MutablePropertyReference1Impl r1 = new kotlin.jvm.internal.MutablePropertyReference1Impl
            java.lang.String r3 = "progressBarRangeInfo"
            java.lang.String r4 = "getProgressBarRangeInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ProgressBarRangeInfo;"
            r1.<init>(r2, r3, r4, r5)
            kotlin.jvm.internal.MutablePropertyReference1 r1 = (kotlin.jvm.internal.MutablePropertyReference1) r1
            kotlin.reflect.KMutableProperty1 r1 = kotlin.jvm.internal.Reflection.mutableProperty1(r1)
            r0[r5] = r1
            kotlin.jvm.internal.MutablePropertyReference1Impl r1 = new kotlin.jvm.internal.MutablePropertyReference1Impl
            java.lang.String r3 = "paneTitle"
            java.lang.String r4 = "getPaneTitle(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;"
            r1.<init>(r2, r3, r4, r5)
            kotlin.jvm.internal.MutablePropertyReference1 r1 = (kotlin.jvm.internal.MutablePropertyReference1) r1
            kotlin.reflect.KMutableProperty1 r1 = kotlin.jvm.internal.Reflection.mutableProperty1(r1)
            r3 = 2
            r0[r3] = r1
            kotlin.jvm.internal.MutablePropertyReference1Impl r1 = new kotlin.jvm.internal.MutablePropertyReference1Impl
            java.lang.String r3 = "liveRegion"
            java.lang.String r4 = "getLiveRegion(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I"
            r1.<init>(r2, r3, r4, r5)
            kotlin.jvm.internal.MutablePropertyReference1 r1 = (kotlin.jvm.internal.MutablePropertyReference1) r1
            kotlin.reflect.KMutableProperty1 r1 = kotlin.jvm.internal.Reflection.mutableProperty1(r1)
            r3 = 3
            r0[r3] = r1
            kotlin.jvm.internal.MutablePropertyReference1Impl r1 = new kotlin.jvm.internal.MutablePropertyReference1Impl
            java.lang.String r3 = "focused"
            java.lang.String r4 = "getFocused(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z"
            r1.<init>(r2, r3, r4, r5)
            kotlin.jvm.internal.MutablePropertyReference1 r1 = (kotlin.jvm.internal.MutablePropertyReference1) r1
            kotlin.reflect.KMutableProperty1 r1 = kotlin.jvm.internal.Reflection.mutableProperty1(r1)
            r3 = 4
            r0[r3] = r1
            kotlin.jvm.internal.MutablePropertyReference1Impl r1 = new kotlin.jvm.internal.MutablePropertyReference1Impl
            java.lang.String r3 = "isContainer"
            java.lang.String r4 = "isContainer(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z"
            r1.<init>(r2, r3, r4, r5)
            kotlin.jvm.internal.MutablePropertyReference1 r1 = (kotlin.jvm.internal.MutablePropertyReference1) r1
            kotlin.reflect.KMutableProperty1 r1 = kotlin.jvm.internal.Reflection.mutableProperty1(r1)
            r3 = 5
            r0[r3] = r1
            kotlin.jvm.internal.MutablePropertyReference1Impl r1 = new kotlin.jvm.internal.MutablePropertyReference1Impl
            java.lang.String r3 = "isTraversalGroup"
            java.lang.String r4 = "isTraversalGroup(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z"
            r1.<init>(r2, r3, r4, r5)
            kotlin.jvm.internal.MutablePropertyReference1 r1 = (kotlin.jvm.internal.MutablePropertyReference1) r1
            kotlin.reflect.KMutableProperty1 r1 = kotlin.jvm.internal.Reflection.mutableProperty1(r1)
            r3 = 6
            r0[r3] = r1
            kotlin.jvm.internal.MutablePropertyReference1Impl r1 = new kotlin.jvm.internal.MutablePropertyReference1Impl
            java.lang.String r3 = "contentType"
            java.lang.String r4 = "getContentType(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/autofill/ContentType;"
            r1.<init>(r2, r3, r4, r5)
            kotlin.jvm.internal.MutablePropertyReference1 r1 = (kotlin.jvm.internal.MutablePropertyReference1) r1
            kotlin.reflect.KMutableProperty1 r1 = kotlin.jvm.internal.Reflection.mutableProperty1(r1)
            r3 = 7
            r0[r3] = r1
            kotlin.jvm.internal.MutablePropertyReference1Impl r1 = new kotlin.jvm.internal.MutablePropertyReference1Impl
            java.lang.String r3 = "contentDataType"
            java.lang.String r4 = "getContentDataType(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I"
            r1.<init>(r2, r3, r4, r5)
            kotlin.jvm.internal.MutablePropertyReference1 r1 = (kotlin.jvm.internal.MutablePropertyReference1) r1
            kotlin.reflect.KMutableProperty1 r1 = kotlin.jvm.internal.Reflection.mutableProperty1(r1)
            r3 = 8
            r0[r3] = r1
            kotlin.jvm.internal.MutablePropertyReference1Impl r1 = new kotlin.jvm.internal.MutablePropertyReference1Impl
            java.lang.String r3 = "traversalIndex"
            java.lang.String r4 = "getTraversalIndex(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)F"
            r1.<init>(r2, r3, r4, r5)
            kotlin.jvm.internal.MutablePropertyReference1 r1 = (kotlin.jvm.internal.MutablePropertyReference1) r1
            kotlin.reflect.KMutableProperty1 r1 = kotlin.jvm.internal.Reflection.mutableProperty1(r1)
            r3 = 9
            r0[r3] = r1
            kotlin.jvm.internal.MutablePropertyReference1Impl r1 = new kotlin.jvm.internal.MutablePropertyReference1Impl
            java.lang.String r3 = "horizontalScrollAxisRange"
            java.lang.String r4 = "getHorizontalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;"
            r1.<init>(r2, r3, r4, r5)
            kotlin.jvm.internal.MutablePropertyReference1 r1 = (kotlin.jvm.internal.MutablePropertyReference1) r1
            kotlin.reflect.KMutableProperty1 r1 = kotlin.jvm.internal.Reflection.mutableProperty1(r1)
            r3 = 10
            r0[r3] = r1
            kotlin.jvm.internal.MutablePropertyReference1Impl r1 = new kotlin.jvm.internal.MutablePropertyReference1Impl
            java.lang.String r3 = "verticalScrollAxisRange"
            java.lang.String r4 = "getVerticalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;"
            r1.<init>(r2, r3, r4, r5)
            kotlin.jvm.internal.MutablePropertyReference1 r1 = (kotlin.jvm.internal.MutablePropertyReference1) r1
            kotlin.reflect.KMutableProperty1 r1 = kotlin.jvm.internal.Reflection.mutableProperty1(r1)
            r3 = 11
            r0[r3] = r1
            kotlin.jvm.internal.MutablePropertyReference1Impl r1 = new kotlin.jvm.internal.MutablePropertyReference1Impl
            java.lang.String r3 = "role"
            java.lang.String r4 = "getRole(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I"
            r1.<init>(r2, r3, r4, r5)
            kotlin.jvm.internal.MutablePropertyReference1 r1 = (kotlin.jvm.internal.MutablePropertyReference1) r1
            kotlin.reflect.KMutableProperty1 r1 = kotlin.jvm.internal.Reflection.mutableProperty1(r1)
            r3 = 12
            r0[r3] = r1
            kotlin.jvm.internal.MutablePropertyReference1Impl r1 = new kotlin.jvm.internal.MutablePropertyReference1Impl
            java.lang.String r3 = "testTag"
            java.lang.String r4 = "getTestTag(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;"
            r1.<init>(r2, r3, r4, r5)
            kotlin.jvm.internal.MutablePropertyReference1 r1 = (kotlin.jvm.internal.MutablePropertyReference1) r1
            kotlin.reflect.KMutableProperty1 r1 = kotlin.jvm.internal.Reflection.mutableProperty1(r1)
            r3 = 13
            r0[r3] = r1
            kotlin.jvm.internal.MutablePropertyReference1Impl r1 = new kotlin.jvm.internal.MutablePropertyReference1Impl
            java.lang.String r3 = "textSubstitution"
            java.lang.String r4 = "getTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;"
            r1.<init>(r2, r3, r4, r5)
            kotlin.jvm.internal.MutablePropertyReference1 r1 = (kotlin.jvm.internal.MutablePropertyReference1) r1
            kotlin.reflect.KMutableProperty1 r1 = kotlin.jvm.internal.Reflection.mutableProperty1(r1)
            r3 = 14
            r0[r3] = r1
            kotlin.jvm.internal.MutablePropertyReference1Impl r1 = new kotlin.jvm.internal.MutablePropertyReference1Impl
            java.lang.String r3 = "isShowingTextSubstitution"
            java.lang.String r4 = "isShowingTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z"
            r1.<init>(r2, r3, r4, r5)
            kotlin.jvm.internal.MutablePropertyReference1 r1 = (kotlin.jvm.internal.MutablePropertyReference1) r1
            kotlin.reflect.KMutableProperty1 r1 = kotlin.jvm.internal.Reflection.mutableProperty1(r1)
            r3 = 15
            r0[r3] = r1
            kotlin.jvm.internal.MutablePropertyReference1Impl r1 = new kotlin.jvm.internal.MutablePropertyReference1Impl
            java.lang.String r3 = "editableText"
            java.lang.String r4 = "getEditableText(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;"
            r1.<init>(r2, r3, r4, r5)
            kotlin.jvm.internal.MutablePropertyReference1 r1 = (kotlin.jvm.internal.MutablePropertyReference1) r1
            kotlin.reflect.KMutableProperty1 r1 = kotlin.jvm.internal.Reflection.mutableProperty1(r1)
            r3 = 16
            r0[r3] = r1
            kotlin.jvm.internal.MutablePropertyReference1Impl r1 = new kotlin.jvm.internal.MutablePropertyReference1Impl
            java.lang.String r3 = "textSelectionRange"
            java.lang.String r4 = "getTextSelectionRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)J"
            r1.<init>(r2, r3, r4, r5)
            kotlin.jvm.internal.MutablePropertyReference1 r1 = (kotlin.jvm.internal.MutablePropertyReference1) r1
            kotlin.reflect.KMutableProperty1 r1 = kotlin.jvm.internal.Reflection.mutableProperty1(r1)
            r3 = 17
            r0[r3] = r1
            kotlin.jvm.internal.MutablePropertyReference1Impl r1 = new kotlin.jvm.internal.MutablePropertyReference1Impl
            java.lang.String r3 = "imeAction"
            java.lang.String r4 = "getImeAction(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I"
            r1.<init>(r2, r3, r4, r5)
            kotlin.jvm.internal.MutablePropertyReference1 r1 = (kotlin.jvm.internal.MutablePropertyReference1) r1
            kotlin.reflect.KMutableProperty1 r1 = kotlin.jvm.internal.Reflection.mutableProperty1(r1)
            r3 = 18
            r0[r3] = r1
            kotlin.jvm.internal.MutablePropertyReference1Impl r1 = new kotlin.jvm.internal.MutablePropertyReference1Impl
            java.lang.String r3 = "selected"
            java.lang.String r4 = "getSelected(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z"
            r1.<init>(r2, r3, r4, r5)
            kotlin.jvm.internal.MutablePropertyReference1 r1 = (kotlin.jvm.internal.MutablePropertyReference1) r1
            kotlin.reflect.KMutableProperty1 r1 = kotlin.jvm.internal.Reflection.mutableProperty1(r1)
            r3 = 19
            r0[r3] = r1
            kotlin.jvm.internal.MutablePropertyReference1Impl r1 = new kotlin.jvm.internal.MutablePropertyReference1Impl
            java.lang.String r3 = "collectionInfo"
            java.lang.String r4 = "getCollectionInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionInfo;"
            r1.<init>(r2, r3, r4, r5)
            kotlin.jvm.internal.MutablePropertyReference1 r1 = (kotlin.jvm.internal.MutablePropertyReference1) r1
            kotlin.reflect.KMutableProperty1 r1 = kotlin.jvm.internal.Reflection.mutableProperty1(r1)
            r3 = 20
            r0[r3] = r1
            kotlin.jvm.internal.MutablePropertyReference1Impl r1 = new kotlin.jvm.internal.MutablePropertyReference1Impl
            java.lang.String r3 = "collectionItemInfo"
            java.lang.String r4 = "getCollectionItemInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionItemInfo;"
            r1.<init>(r2, r3, r4, r5)
            kotlin.jvm.internal.MutablePropertyReference1 r1 = (kotlin.jvm.internal.MutablePropertyReference1) r1
            kotlin.reflect.KMutableProperty1 r1 = kotlin.jvm.internal.Reflection.mutableProperty1(r1)
            r3 = 21
            r0[r3] = r1
            kotlin.jvm.internal.MutablePropertyReference1Impl r1 = new kotlin.jvm.internal.MutablePropertyReference1Impl
            java.lang.String r3 = "toggleableState"
            java.lang.String r4 = "getToggleableState(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/state/ToggleableState;"
            r1.<init>(r2, r3, r4, r5)
            kotlin.jvm.internal.MutablePropertyReference1 r1 = (kotlin.jvm.internal.MutablePropertyReference1) r1
            kotlin.reflect.KMutableProperty1 r1 = kotlin.jvm.internal.Reflection.mutableProperty1(r1)
            r3 = 22
            r0[r3] = r1
            kotlin.jvm.internal.MutablePropertyReference1Impl r1 = new kotlin.jvm.internal.MutablePropertyReference1Impl
            java.lang.String r3 = "isEditable"
            java.lang.String r4 = "isEditable(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z"
            r1.<init>(r2, r3, r4, r5)
            kotlin.jvm.internal.MutablePropertyReference1 r1 = (kotlin.jvm.internal.MutablePropertyReference1) r1
            kotlin.reflect.KMutableProperty1 r1 = kotlin.jvm.internal.Reflection.mutableProperty1(r1)
            r3 = 23
            r0[r3] = r1
            kotlin.jvm.internal.MutablePropertyReference1Impl r1 = new kotlin.jvm.internal.MutablePropertyReference1Impl
            java.lang.String r3 = "maxTextLength"
            java.lang.String r4 = "getMaxTextLength(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I"
            r1.<init>(r2, r3, r4, r5)
            kotlin.jvm.internal.MutablePropertyReference1 r1 = (kotlin.jvm.internal.MutablePropertyReference1) r1
            kotlin.reflect.KMutableProperty1 r1 = kotlin.jvm.internal.Reflection.mutableProperty1(r1)
            r3 = 24
            r0[r3] = r1
            kotlin.jvm.internal.MutablePropertyReference1Impl r1 = new kotlin.jvm.internal.MutablePropertyReference1Impl
            java.lang.String r3 = "customActions"
            java.lang.String r4 = "getCustomActions(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/util/List;"
            r1.<init>(r2, r3, r4, r5)
            kotlin.jvm.internal.MutablePropertyReference1 r1 = (kotlin.jvm.internal.MutablePropertyReference1) r1
            kotlin.reflect.KMutableProperty1 r1 = kotlin.jvm.internal.Reflection.mutableProperty1(r1)
            r2 = 25
            r0[r2] = r1
            androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties = r0
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            r0.getStateDescription()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            r0.getProgressBarRangeInfo()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            r0.getPaneTitle()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            r0.getLiveRegion()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            r0.getFocused()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            r0.getIsTraversalGroup()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            r0.getIsTraversalGroup()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            r0.getContentType$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            r0.getContentDataType$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            r0.getTraversalIndex()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            r0.getHorizontalScrollAxisRange()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            r0.getVerticalScrollAxisRange()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            r0.getRole()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            r0.getTestTag()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            r0.getTextSubstitution()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            r0.getIsShowingTextSubstitution()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            r0.getEditableText()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            r0.getTextSelectionRange()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            r0.getImeAction()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            r0.getSelected()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            r0.getCollectionInfo()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            r0.getCollectionItemInfo()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            r0.getToggleableState()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            r0.getIsEditable()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            r0.getMaxTextLength()
            androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            r0.getCustomActions()
            return
    }

    public static final <T> androidx.compose.ui.semantics.SemanticsPropertyKey<T> AccessibilityKey(java.lang.String r2) {
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = new androidx.compose.ui.semantics.SemanticsPropertyKey
            r1 = 1
            r0.<init>(r2, r1)
            return r0
    }

    public static final <T> androidx.compose.ui.semantics.SemanticsPropertyKey<T> AccessibilityKey(java.lang.String r2, kotlin.jvm.functions.Function2<? super T, ? super T, ? extends T> r3) {
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = new androidx.compose.ui.semantics.SemanticsPropertyKey
            r1 = 1
            r0.<init>(r2, r1, r3)
            return r0
    }

    private static final <T extends kotlin.Function<? extends java.lang.Boolean>> androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.semantics.AccessibilityAction<T>> ActionPropertyKey(java.lang.String r1) {
            androidx.compose.ui.semantics.SemanticsPropertiesKt$ActionPropertyKey$1 r0 = androidx.compose.ui.semantics.SemanticsPropertiesKt$ActionPropertyKey$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.ui.semantics.SemanticsPropertyKey r1 = AccessibilityKey(r1, r0)
            return r1
    }

    public static final /* synthetic */ java.lang.Object access$throwSemanticsGetNotSupported() {
            java.lang.Object r0 = throwSemanticsGetNotSupported()
            return r0
    }

    public static final void clearTextSubstitution(androidx.compose.ui.semantics.SemanticsPropertyReceiver r2, java.lang.String r3, kotlin.jvm.functions.Function0<java.lang.Boolean> r4) {
            androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getClearTextSubstitution()
            androidx.compose.ui.semantics.AccessibilityAction r1 = new androidx.compose.ui.semantics.AccessibilityAction
            kotlin.Function r4 = (kotlin.Function) r4
            r1.<init>(r3, r4)
            r2.set(r0, r1)
            return
    }

    public static /* synthetic */ void clearTextSubstitution$default(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0, java.lang.String r1, kotlin.jvm.functions.Function0 r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            clearTextSubstitution(r0, r1, r2)
            return
    }

    public static final void collapse(androidx.compose.ui.semantics.SemanticsPropertyReceiver r2, java.lang.String r3, kotlin.jvm.functions.Function0<java.lang.Boolean> r4) {
            androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getCollapse()
            androidx.compose.ui.semantics.AccessibilityAction r1 = new androidx.compose.ui.semantics.AccessibilityAction
            kotlin.Function r4 = (kotlin.Function) r4
            r1.<init>(r3, r4)
            r2.set(r0, r1)
            return
    }

    public static /* synthetic */ void collapse$default(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0, java.lang.String r1, kotlin.jvm.functions.Function0 r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            collapse(r0, r1, r2)
            return
    }

    public static final void copyText(androidx.compose.ui.semantics.SemanticsPropertyReceiver r2, java.lang.String r3, kotlin.jvm.functions.Function0<java.lang.Boolean> r4) {
            androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getCopyText()
            androidx.compose.ui.semantics.AccessibilityAction r1 = new androidx.compose.ui.semantics.AccessibilityAction
            kotlin.Function r4 = (kotlin.Function) r4
            r1.<init>(r3, r4)
            r2.set(r0, r1)
            return
    }

    public static /* synthetic */ void copyText$default(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0, java.lang.String r1, kotlin.jvm.functions.Function0 r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            copyText(r0, r1, r2)
            return
    }

    public static final void cutText(androidx.compose.ui.semantics.SemanticsPropertyReceiver r2, java.lang.String r3, kotlin.jvm.functions.Function0<java.lang.Boolean> r4) {
            androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getCutText()
            androidx.compose.ui.semantics.AccessibilityAction r1 = new androidx.compose.ui.semantics.AccessibilityAction
            kotlin.Function r4 = (kotlin.Function) r4
            r1.<init>(r3, r4)
            r2.set(r0, r1)
            return
    }

    public static /* synthetic */ void cutText$default(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0, java.lang.String r1, kotlin.jvm.functions.Function0 r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            cutText(r0, r1, r2)
            return
    }

    public static final void dialog(androidx.compose.ui.semantics.SemanticsPropertyReceiver r2) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getIsDialog()
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            r2.set(r0, r1)
            return
    }

    public static final void disabled(androidx.compose.ui.semantics.SemanticsPropertyReceiver r2) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getDisabled()
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            r2.set(r0, r1)
            return
    }

    public static final void dismiss(androidx.compose.ui.semantics.SemanticsPropertyReceiver r2, java.lang.String r3, kotlin.jvm.functions.Function0<java.lang.Boolean> r4) {
            androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getDismiss()
            androidx.compose.ui.semantics.AccessibilityAction r1 = new androidx.compose.ui.semantics.AccessibilityAction
            kotlin.Function r4 = (kotlin.Function) r4
            r1.<init>(r3, r4)
            r2.set(r0, r1)
            return
    }

    public static /* synthetic */ void dismiss$default(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0, java.lang.String r1, kotlin.jvm.functions.Function0 r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            dismiss(r0, r1, r2)
            return
    }

    public static final void error(androidx.compose.ui.semantics.SemanticsPropertyReceiver r1, java.lang.String r2) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getError()
            r1.set(r0, r2)
            return
    }

    public static final void expand(androidx.compose.ui.semantics.SemanticsPropertyReceiver r2, java.lang.String r3, kotlin.jvm.functions.Function0<java.lang.Boolean> r4) {
            androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getExpand()
            androidx.compose.ui.semantics.AccessibilityAction r1 = new androidx.compose.ui.semantics.AccessibilityAction
            kotlin.Function r4 = (kotlin.Function) r4
            r1.<init>(r3, r4)
            r2.set(r0, r1)
            return
    }

    public static /* synthetic */ void expand$default(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0, java.lang.String r1, kotlin.jvm.functions.Function0 r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            expand(r0, r1, r2)
            return
    }

    public static final androidx.compose.ui.semantics.CollectionInfo getCollectionInfo(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getCollectionInfo()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 20
            r1 = r1[r2]
            java.lang.Object r3 = r0.getValue(r3, r1)
            androidx.compose.ui.semantics.CollectionInfo r3 = (androidx.compose.ui.semantics.CollectionInfo) r3
            return r3
    }

    private static java.lang.Object getCollectionInfo$delegate(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getCollectionInfo()
            return r0
    }

    public static final androidx.compose.ui.semantics.CollectionItemInfo getCollectionItemInfo(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getCollectionItemInfo()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 21
            r1 = r1[r2]
            java.lang.Object r3 = r0.getValue(r3, r1)
            androidx.compose.ui.semantics.CollectionItemInfo r3 = (androidx.compose.ui.semantics.CollectionItemInfo) r3
            return r3
    }

    private static java.lang.Object getCollectionItemInfo$delegate(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getCollectionItemInfo()
            return r0
    }

    public static final int getContentDataType(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getContentDataType$ui_release()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 8
            r1 = r1[r2]
            java.lang.Object r3 = r0.getValue(r3, r1)
            androidx.compose.ui.autofill.ContentDataType r3 = (androidx.compose.ui.autofill.ContentDataType) r3
            int r3 = r3.m3463unboximpl()
            return r3
    }

    private static java.lang.Object getContentDataType$delegate(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getContentDataType$ui_release()
            return r0
    }

    public static final java.lang.String getContentDescription(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0) {
            java.lang.Object r0 = throwSemanticsGetNotSupported()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    public static final androidx.compose.ui.autofill.ContentType getContentType(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getContentType$ui_release()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 7
            r1 = r1[r2]
            java.lang.Object r3 = r0.getValue(r3, r1)
            androidx.compose.ui.autofill.ContentType r3 = (androidx.compose.ui.autofill.ContentType) r3
            return r3
    }

    private static java.lang.Object getContentType$delegate(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getContentType$ui_release()
            return r0
    }

    public static final java.util.List<androidx.compose.ui.semantics.CustomAccessibilityAction> getCustomActions(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3) {
            androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getCustomActions()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 25
            r1 = r1[r2]
            java.lang.Object r3 = r0.getValue(r3, r1)
            java.util.List r3 = (java.util.List) r3
            return r3
    }

    private static java.lang.Object getCustomActions$delegate(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0) {
            androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getCustomActions()
            return r0
    }

    public static final androidx.compose.ui.text.AnnotatedString getEditableText(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getEditableText()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 16
            r1 = r1[r2]
            java.lang.Object r3 = r0.getValue(r3, r1)
            androidx.compose.ui.text.AnnotatedString r3 = (androidx.compose.ui.text.AnnotatedString) r3
            return r3
    }

    private static java.lang.Object getEditableText$delegate(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getEditableText()
            return r0
    }

    public static final boolean getFocused(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getFocused()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 4
            r1 = r1[r2]
            java.lang.Object r3 = r0.getValue(r3, r1)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            return r3
    }

    private static java.lang.Object getFocused$delegate(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getFocused()
            return r0
    }

    public static final androidx.compose.ui.semantics.ScrollAxisRange getHorizontalScrollAxisRange(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getHorizontalScrollAxisRange()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 10
            r1 = r1[r2]
            java.lang.Object r3 = r0.getValue(r3, r1)
            androidx.compose.ui.semantics.ScrollAxisRange r3 = (androidx.compose.ui.semantics.ScrollAxisRange) r3
            return r3
    }

    private static java.lang.Object getHorizontalScrollAxisRange$delegate(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getHorizontalScrollAxisRange()
            return r0
    }

    @kotlin.Deprecated(message = "Pass the ImeAction to onImeAction instead.")
    public static final int getImeAction(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getImeAction()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 18
            r1 = r1[r2]
            java.lang.Object r3 = r0.getValue(r3, r1)
            androidx.compose.ui.text.input.ImeAction r3 = (androidx.compose.ui.text.input.ImeAction) r3
            int r3 = r3.m5952unboximpl()
            return r3
    }

    @kotlin.Deprecated(message = "Pass the ImeAction to onImeAction instead.")
    public static /* synthetic */ void getImeAction$annotations(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0) {
            return
    }

    private static java.lang.Object getImeAction$delegate(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getImeAction()
            return r0
    }

    public static final int getLiveRegion(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getLiveRegion()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 3
            r1 = r1[r2]
            java.lang.Object r3 = r0.getValue(r3, r1)
            androidx.compose.ui.semantics.LiveRegionMode r3 = (androidx.compose.ui.semantics.LiveRegionMode) r3
            int r3 = r3.m5584unboximpl()
            return r3
    }

    private static java.lang.Object getLiveRegion$delegate(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getLiveRegion()
            return r0
    }

    public static final int getMaxTextLength(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getMaxTextLength()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 24
            r1 = r1[r2]
            java.lang.Object r3 = r0.getValue(r3, r1)
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            return r3
    }

    private static java.lang.Object getMaxTextLength$delegate(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getMaxTextLength()
            return r0
    }

    public static final java.lang.String getPaneTitle(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getPaneTitle()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 2
            r1 = r1[r2]
            java.lang.Object r3 = r0.getValue(r3, r1)
            java.lang.String r3 = (java.lang.String) r3
            return r3
    }

    private static java.lang.Object getPaneTitle$delegate(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getPaneTitle()
            return r0
    }

    public static final androidx.compose.ui.semantics.ProgressBarRangeInfo getProgressBarRangeInfo(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getProgressBarRangeInfo()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 1
            r1 = r1[r2]
            java.lang.Object r3 = r0.getValue(r3, r1)
            androidx.compose.ui.semantics.ProgressBarRangeInfo r3 = (androidx.compose.ui.semantics.ProgressBarRangeInfo) r3
            return r3
    }

    private static java.lang.Object getProgressBarRangeInfo$delegate(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getProgressBarRangeInfo()
            return r0
    }

    public static final int getRole(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getRole()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 12
            r1 = r1[r2]
            java.lang.Object r3 = r0.getValue(r3, r1)
            androidx.compose.ui.semantics.Role r3 = (androidx.compose.ui.semantics.Role) r3
            int r3 = r3.m5593unboximpl()
            return r3
    }

    private static java.lang.Object getRole$delegate(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getRole()
            return r0
    }

    public static final void getScrollViewportLength(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3, java.lang.String r4, kotlin.jvm.functions.Function0<java.lang.Float> r5) {
            androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getGetScrollViewportLength()
            androidx.compose.ui.semantics.AccessibilityAction r1 = new androidx.compose.ui.semantics.AccessibilityAction
            androidx.compose.ui.semantics.SemanticsPropertiesKt$getScrollViewportLength$1 r2 = new androidx.compose.ui.semantics.SemanticsPropertiesKt$getScrollViewportLength$1
            r2.<init>(r5)
            kotlin.Function r2 = (kotlin.Function) r2
            r1.<init>(r4, r2)
            r3.set(r0, r1)
            return
    }

    public static /* synthetic */ void getScrollViewportLength$default(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0, java.lang.String r1, kotlin.jvm.functions.Function0 r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            getScrollViewportLength(r0, r1, r2)
            return
    }

    public static final boolean getSelected(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getSelected()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 19
            r1 = r1[r2]
            java.lang.Object r3 = r0.getValue(r3, r1)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            return r3
    }

    private static java.lang.Object getSelected$delegate(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getSelected()
            return r0
    }

    public static final java.lang.String getStateDescription(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getStateDescription()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 0
            r1 = r1[r2]
            java.lang.Object r3 = r0.getValue(r3, r1)
            java.lang.String r3 = (java.lang.String) r3
            return r3
    }

    private static java.lang.Object getStateDescription$delegate(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getStateDescription()
            return r0
    }

    public static final java.lang.String getTestTag(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getTestTag()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 13
            r1 = r1[r2]
            java.lang.Object r3 = r0.getValue(r3, r1)
            java.lang.String r3 = (java.lang.String) r3
            return r3
    }

    private static java.lang.Object getTestTag$delegate(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getTestTag()
            return r0
    }

    public static final androidx.compose.ui.text.AnnotatedString getText(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0) {
            java.lang.Object r0 = throwSemanticsGetNotSupported()
            androidx.compose.ui.text.AnnotatedString r0 = (androidx.compose.ui.text.AnnotatedString) r0
            return r0
    }

    public static final void getTextLayoutResult(androidx.compose.ui.semantics.SemanticsPropertyReceiver r2, java.lang.String r3, kotlin.jvm.functions.Function1<? super java.util.List<androidx.compose.ui.text.TextLayoutResult>, java.lang.Boolean> r4) {
            androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getGetTextLayoutResult()
            androidx.compose.ui.semantics.AccessibilityAction r1 = new androidx.compose.ui.semantics.AccessibilityAction
            kotlin.Function r4 = (kotlin.Function) r4
            r1.<init>(r3, r4)
            r2.set(r0, r1)
            return
    }

    public static /* synthetic */ void getTextLayoutResult$default(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0, java.lang.String r1, kotlin.jvm.functions.Function1 r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            getTextLayoutResult(r0, r1, r2)
            return
    }

    public static final long getTextSelectionRange(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getTextSelectionRange()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 17
            r1 = r1[r2]
            java.lang.Object r3 = r0.getValue(r3, r1)
            androidx.compose.ui.text.TextRange r3 = (androidx.compose.ui.text.TextRange) r3
            long r0 = r3.m5788unboximpl()
            return r0
    }

    private static java.lang.Object getTextSelectionRange$delegate(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getTextSelectionRange()
            return r0
    }

    public static final androidx.compose.ui.text.AnnotatedString getTextSubstitution(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getTextSubstitution()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 14
            r1 = r1[r2]
            java.lang.Object r3 = r0.getValue(r3, r1)
            androidx.compose.ui.text.AnnotatedString r3 = (androidx.compose.ui.text.AnnotatedString) r3
            return r3
    }

    private static java.lang.Object getTextSubstitution$delegate(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getTextSubstitution()
            return r0
    }

    public static final androidx.compose.ui.state.ToggleableState getToggleableState(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getToggleableState()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 22
            r1 = r1[r2]
            java.lang.Object r3 = r0.getValue(r3, r1)
            androidx.compose.ui.state.ToggleableState r3 = (androidx.compose.ui.state.ToggleableState) r3
            return r3
    }

    private static java.lang.Object getToggleableState$delegate(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getToggleableState()
            return r0
    }

    public static final float getTraversalIndex(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getTraversalIndex()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 9
            r1 = r1[r2]
            java.lang.Object r3 = r0.getValue(r3, r1)
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            return r3
    }

    private static java.lang.Object getTraversalIndex$delegate(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getTraversalIndex()
            return r0
    }

    public static final androidx.compose.ui.semantics.ScrollAxisRange getVerticalScrollAxisRange(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getVerticalScrollAxisRange()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 11
            r1 = r1[r2]
            java.lang.Object r3 = r0.getValue(r3, r1)
            androidx.compose.ui.semantics.ScrollAxisRange r3 = (androidx.compose.ui.semantics.ScrollAxisRange) r3
            return r3
    }

    private static java.lang.Object getVerticalScrollAxisRange$delegate(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getVerticalScrollAxisRange()
            return r0
    }

    public static final void heading(androidx.compose.ui.semantics.SemanticsPropertyReceiver r2) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getHeading()
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            r2.set(r0, r1)
            return
    }

    public static final void indexForKey(androidx.compose.ui.semantics.SemanticsPropertyReceiver r1, kotlin.jvm.functions.Function1<java.lang.Object, java.lang.Integer> r2) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getIndexForKey()
            r1.set(r0, r2)
            return
    }

    public static final void insertTextAtCursor(androidx.compose.ui.semantics.SemanticsPropertyReceiver r2, java.lang.String r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.AnnotatedString, java.lang.Boolean> r4) {
            androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getInsertTextAtCursor()
            androidx.compose.ui.semantics.AccessibilityAction r1 = new androidx.compose.ui.semantics.AccessibilityAction
            kotlin.Function r4 = (kotlin.Function) r4
            r1.<init>(r3, r4)
            r2.set(r0, r1)
            return
    }

    public static /* synthetic */ void insertTextAtCursor$default(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0, java.lang.String r1, kotlin.jvm.functions.Function1 r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            insertTextAtCursor(r0, r1, r2)
            return
    }

    public static final void invisibleToUser(androidx.compose.ui.semantics.SemanticsPropertyReceiver r2) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getInvisibleToUser()
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            r2.set(r0, r1)
            return
    }

    public static final boolean isContainer(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getIsTraversalGroup()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 5
            r1 = r1[r2]
            java.lang.Object r3 = r0.getValue(r3, r1)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            return r3
    }

    @kotlin.Deprecated(message = "Use `isTraversalGroup` instead.", replaceWith = @kotlin.ReplaceWith(expression = "isTraversalGroup", imports = {}))
    public static /* synthetic */ void isContainer$annotations(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0) {
            return
    }

    private static java.lang.Object isContainer$delegate(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getIsTraversalGroup()
            return r0
    }

    public static final boolean isEditable(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getIsEditable()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 23
            r1 = r1[r2]
            java.lang.Object r3 = r0.getValue(r3, r1)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            return r3
    }

    private static java.lang.Object isEditable$delegate(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getIsEditable()
            return r0
    }

    public static final boolean isShowingTextSubstitution(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getIsShowingTextSubstitution()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 15
            r1 = r1[r2]
            java.lang.Object r3 = r0.getValue(r3, r1)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            return r3
    }

    private static java.lang.Object isShowingTextSubstitution$delegate(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getIsShowingTextSubstitution()
            return r0
    }

    public static final boolean isTraversalGroup(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getIsTraversalGroup()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 6
            r1 = r1[r2]
            java.lang.Object r3 = r0.getValue(r3, r1)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            return r3
    }

    private static java.lang.Object isTraversalGroup$delegate(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getIsTraversalGroup()
            return r0
    }

    public static final void onAutofillText(androidx.compose.ui.semantics.SemanticsPropertyReceiver r2, java.lang.String r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.AnnotatedString, java.lang.Boolean> r4) {
            androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getOnAutofillText$ui_release()
            androidx.compose.ui.semantics.AccessibilityAction r1 = new androidx.compose.ui.semantics.AccessibilityAction
            kotlin.Function r4 = (kotlin.Function) r4
            r1.<init>(r3, r4)
            r2.set(r0, r1)
            return
    }

    public static /* synthetic */ void onAutofillText$default(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0, java.lang.String r1, kotlin.jvm.functions.Function1 r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            onAutofillText(r0, r1, r2)
            return
    }

    public static final void onClick(androidx.compose.ui.semantics.SemanticsPropertyReceiver r2, java.lang.String r3, kotlin.jvm.functions.Function0<java.lang.Boolean> r4) {
            androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getOnClick()
            androidx.compose.ui.semantics.AccessibilityAction r1 = new androidx.compose.ui.semantics.AccessibilityAction
            kotlin.Function r4 = (kotlin.Function) r4
            r1.<init>(r3, r4)
            r2.set(r0, r1)
            return
    }

    public static /* synthetic */ void onClick$default(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0, java.lang.String r1, kotlin.jvm.functions.Function0 r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            onClick(r0, r1, r2)
            return
    }

    /* renamed from: onImeAction-9UiTYpY  reason: not valid java name */
    public static final void m5608onImeAction9UiTYpY(androidx.compose.ui.semantics.SemanticsPropertyReceiver r1, int r2, java.lang.String r3, kotlin.jvm.functions.Function0<java.lang.Boolean> r4) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getImeAction()
            androidx.compose.ui.text.input.ImeAction r2 = androidx.compose.ui.text.input.ImeAction.m5946boximpl(r2)
            r1.set(r0, r2)
            androidx.compose.ui.semantics.SemanticsActions r2 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r2 = r2.getOnImeAction()
            androidx.compose.ui.semantics.AccessibilityAction r0 = new androidx.compose.ui.semantics.AccessibilityAction
            kotlin.Function r4 = (kotlin.Function) r4
            r0.<init>(r3, r4)
            r1.set(r2, r0)
            return
    }

    /* renamed from: onImeAction-9UiTYpY$default  reason: not valid java name */
    public static /* synthetic */ void m5609onImeAction9UiTYpY$default(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0, int r1, java.lang.String r2, kotlin.jvm.functions.Function0 r3, int r4, java.lang.Object r5) {
            r4 = r4 & 2
            if (r4 == 0) goto L5
            r2 = 0
        L5:
            m5608onImeAction9UiTYpY(r0, r1, r2, r3)
            return
    }

    public static final void onLongClick(androidx.compose.ui.semantics.SemanticsPropertyReceiver r2, java.lang.String r3, kotlin.jvm.functions.Function0<java.lang.Boolean> r4) {
            androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getOnLongClick()
            androidx.compose.ui.semantics.AccessibilityAction r1 = new androidx.compose.ui.semantics.AccessibilityAction
            kotlin.Function r4 = (kotlin.Function) r4
            r1.<init>(r3, r4)
            r2.set(r0, r1)
            return
    }

    public static /* synthetic */ void onLongClick$default(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0, java.lang.String r1, kotlin.jvm.functions.Function0 r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            onLongClick(r0, r1, r2)
            return
    }

    public static final void pageDown(androidx.compose.ui.semantics.SemanticsPropertyReceiver r2, java.lang.String r3, kotlin.jvm.functions.Function0<java.lang.Boolean> r4) {
            androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getPageDown()
            androidx.compose.ui.semantics.AccessibilityAction r1 = new androidx.compose.ui.semantics.AccessibilityAction
            kotlin.Function r4 = (kotlin.Function) r4
            r1.<init>(r3, r4)
            r2.set(r0, r1)
            return
    }

    public static /* synthetic */ void pageDown$default(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0, java.lang.String r1, kotlin.jvm.functions.Function0 r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            pageDown(r0, r1, r2)
            return
    }

    public static final void pageLeft(androidx.compose.ui.semantics.SemanticsPropertyReceiver r2, java.lang.String r3, kotlin.jvm.functions.Function0<java.lang.Boolean> r4) {
            androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getPageLeft()
            androidx.compose.ui.semantics.AccessibilityAction r1 = new androidx.compose.ui.semantics.AccessibilityAction
            kotlin.Function r4 = (kotlin.Function) r4
            r1.<init>(r3, r4)
            r2.set(r0, r1)
            return
    }

    public static /* synthetic */ void pageLeft$default(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0, java.lang.String r1, kotlin.jvm.functions.Function0 r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            pageLeft(r0, r1, r2)
            return
    }

    public static final void pageRight(androidx.compose.ui.semantics.SemanticsPropertyReceiver r2, java.lang.String r3, kotlin.jvm.functions.Function0<java.lang.Boolean> r4) {
            androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getPageRight()
            androidx.compose.ui.semantics.AccessibilityAction r1 = new androidx.compose.ui.semantics.AccessibilityAction
            kotlin.Function r4 = (kotlin.Function) r4
            r1.<init>(r3, r4)
            r2.set(r0, r1)
            return
    }

    public static /* synthetic */ void pageRight$default(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0, java.lang.String r1, kotlin.jvm.functions.Function0 r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            pageRight(r0, r1, r2)
            return
    }

    public static final void pageUp(androidx.compose.ui.semantics.SemanticsPropertyReceiver r2, java.lang.String r3, kotlin.jvm.functions.Function0<java.lang.Boolean> r4) {
            androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getPageUp()
            androidx.compose.ui.semantics.AccessibilityAction r1 = new androidx.compose.ui.semantics.AccessibilityAction
            kotlin.Function r4 = (kotlin.Function) r4
            r1.<init>(r3, r4)
            r2.set(r0, r1)
            return
    }

    public static /* synthetic */ void pageUp$default(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0, java.lang.String r1, kotlin.jvm.functions.Function0 r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            pageUp(r0, r1, r2)
            return
    }

    public static final void password(androidx.compose.ui.semantics.SemanticsPropertyReceiver r2) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getPassword()
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            r2.set(r0, r1)
            return
    }

    public static final void pasteText(androidx.compose.ui.semantics.SemanticsPropertyReceiver r2, java.lang.String r3, kotlin.jvm.functions.Function0<java.lang.Boolean> r4) {
            androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getPasteText()
            androidx.compose.ui.semantics.AccessibilityAction r1 = new androidx.compose.ui.semantics.AccessibilityAction
            kotlin.Function r4 = (kotlin.Function) r4
            r1.<init>(r3, r4)
            r2.set(r0, r1)
            return
    }

    public static /* synthetic */ void pasteText$default(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0, java.lang.String r1, kotlin.jvm.functions.Function0 r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            pasteText(r0, r1, r2)
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.ERROR, message = "Use `SemanticsPropertyReceiver.onImeAction` instead.", replaceWith = @kotlin.ReplaceWith(expression = "onImeAction(imeActionType = ImeAction.Default, label = label, action = action)", imports = {"androidx.compose.ui.semantics.onImeAction", "androidx.compose.ui.text.input.ImeAction"}))
    public static final void performImeAction(androidx.compose.ui.semantics.SemanticsPropertyReceiver r2, java.lang.String r3, kotlin.jvm.functions.Function0<java.lang.Boolean> r4) {
            androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getOnImeAction()
            androidx.compose.ui.semantics.AccessibilityAction r1 = new androidx.compose.ui.semantics.AccessibilityAction
            kotlin.Function r4 = (kotlin.Function) r4
            r1.<init>(r3, r4)
            r2.set(r0, r1)
            return
    }

    public static /* synthetic */ void performImeAction$default(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0, java.lang.String r1, kotlin.jvm.functions.Function0 r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            performImeAction(r0, r1, r2)
            return
    }

    public static final void popup(androidx.compose.ui.semantics.SemanticsPropertyReceiver r2) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getIsPopup()
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            r2.set(r0, r1)
            return
    }

    public static final void requestFocus(androidx.compose.ui.semantics.SemanticsPropertyReceiver r2, java.lang.String r3, kotlin.jvm.functions.Function0<java.lang.Boolean> r4) {
            androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getRequestFocus()
            androidx.compose.ui.semantics.AccessibilityAction r1 = new androidx.compose.ui.semantics.AccessibilityAction
            kotlin.Function r4 = (kotlin.Function) r4
            r1.<init>(r3, r4)
            r2.set(r0, r1)
            return
    }

    public static /* synthetic */ void requestFocus$default(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0, java.lang.String r1, kotlin.jvm.functions.Function0 r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            requestFocus(r0, r1, r2)
            return
    }

    public static final void scrollBy(androidx.compose.ui.semantics.SemanticsPropertyReceiver r2, java.lang.String r3, kotlin.jvm.functions.Function2<? super java.lang.Float, ? super java.lang.Float, java.lang.Boolean> r4) {
            androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getScrollBy()
            androidx.compose.ui.semantics.AccessibilityAction r1 = new androidx.compose.ui.semantics.AccessibilityAction
            kotlin.Function r4 = (kotlin.Function) r4
            r1.<init>(r3, r4)
            r2.set(r0, r1)
            return
    }

    public static /* synthetic */ void scrollBy$default(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0, java.lang.String r1, kotlin.jvm.functions.Function2 r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            scrollBy(r0, r1, r2)
            return
    }

    public static final void scrollByOffset(androidx.compose.ui.semantics.SemanticsPropertyReceiver r1, kotlin.jvm.functions.Function2<? super androidx.compose.ui.geometry.Offset, ? super kotlin.coroutines.Continuation<? super androidx.compose.ui.geometry.Offset>, ? extends java.lang.Object> r2) {
            androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getScrollByOffset()
            r1.set(r0, r2)
            return
    }

    public static final void scrollToIndex(androidx.compose.ui.semantics.SemanticsPropertyReceiver r2, java.lang.String r3, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Boolean> r4) {
            androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getScrollToIndex()
            androidx.compose.ui.semantics.AccessibilityAction r1 = new androidx.compose.ui.semantics.AccessibilityAction
            kotlin.Function r4 = (kotlin.Function) r4
            r1.<init>(r3, r4)
            r2.set(r0, r1)
            return
    }

    public static /* synthetic */ void scrollToIndex$default(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0, java.lang.String r1, kotlin.jvm.functions.Function1 r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            scrollToIndex(r0, r1, r2)
            return
    }

    public static final void selectableGroup(androidx.compose.ui.semantics.SemanticsPropertyReceiver r2) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getSelectableGroup()
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            r2.set(r0, r1)
            return
    }

    public static final void setCollectionInfo(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3, androidx.compose.ui.semantics.CollectionInfo r4) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getCollectionInfo()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 20
            r1 = r1[r2]
            r0.setValue(r3, r1, r4)
            return
    }

    public static final void setCollectionItemInfo(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3, androidx.compose.ui.semantics.CollectionItemInfo r4) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getCollectionItemInfo()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 21
            r1 = r1[r2]
            r0.setValue(r3, r1, r4)
            return
    }

    public static final void setContainer(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3, boolean r4) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getIsTraversalGroup()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 5
            r1 = r1[r2]
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r0.setValue(r3, r1, r4)
            return
    }

    /* renamed from: setContentDataType-NTL_tik  reason: not valid java name */
    public static final void m5610setContentDataTypeNTL_tik(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3, int r4) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getContentDataType$ui_release()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 8
            r1 = r1[r2]
            androidx.compose.ui.autofill.ContentDataType r4 = androidx.compose.ui.autofill.ContentDataType.m3457boximpl(r4)
            r0.setValue(r3, r1, r4)
            return
    }

    public static final void setContentDescription(androidx.compose.ui.semantics.SemanticsPropertyReceiver r1, java.lang.String r2) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getContentDescription()
            java.util.List r2 = kotlin.collections.CollectionsKt.listOf(r2)
            r1.set(r0, r2)
            return
    }

    public static final void setContentType(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3, androidx.compose.ui.autofill.ContentType r4) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getContentType$ui_release()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 7
            r1 = r1[r2]
            r0.setValue(r3, r1, r4)
            return
    }

    public static final void setCustomActions(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3, java.util.List<androidx.compose.ui.semantics.CustomAccessibilityAction> r4) {
            androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getCustomActions()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 25
            r1 = r1[r2]
            r0.setValue(r3, r1, r4)
            return
    }

    public static final void setEditable(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3, boolean r4) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getIsEditable()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 23
            r1 = r1[r2]
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r0.setValue(r3, r1, r4)
            return
    }

    public static final void setEditableText(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3, androidx.compose.ui.text.AnnotatedString r4) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getEditableText()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 16
            r1 = r1[r2]
            r0.setValue(r3, r1, r4)
            return
    }

    public static final void setFocused(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3, boolean r4) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getFocused()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 4
            r1 = r1[r2]
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r0.setValue(r3, r1, r4)
            return
    }

    public static final void setHorizontalScrollAxisRange(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3, androidx.compose.ui.semantics.ScrollAxisRange r4) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getHorizontalScrollAxisRange()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 10
            r1 = r1[r2]
            r0.setValue(r3, r1, r4)
            return
    }

    @kotlin.Deprecated(message = "Pass the ImeAction to onImeAction instead.")
    /* renamed from: setImeAction-4L7nppU  reason: not valid java name */
    public static final void m5611setImeAction4L7nppU(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3, int r4) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getImeAction()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 18
            r1 = r1[r2]
            androidx.compose.ui.text.input.ImeAction r4 = androidx.compose.ui.text.input.ImeAction.m5946boximpl(r4)
            r0.setValue(r3, r1, r4)
            return
    }

    /* renamed from: setLiveRegion-hR3wRGc  reason: not valid java name */
    public static final void m5612setLiveRegionhR3wRGc(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3, int r4) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getLiveRegion()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 3
            r1 = r1[r2]
            androidx.compose.ui.semantics.LiveRegionMode r4 = androidx.compose.ui.semantics.LiveRegionMode.m5578boximpl(r4)
            r0.setValue(r3, r1, r4)
            return
    }

    public static final void setMaxTextLength(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3, int r4) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getMaxTextLength()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 24
            r1 = r1[r2]
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r0.setValue(r3, r1, r4)
            return
    }

    public static final void setPaneTitle(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3, java.lang.String r4) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getPaneTitle()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 2
            r1 = r1[r2]
            r0.setValue(r3, r1, r4)
            return
    }

    public static final void setProgress(androidx.compose.ui.semantics.SemanticsPropertyReceiver r2, java.lang.String r3, kotlin.jvm.functions.Function1<? super java.lang.Float, java.lang.Boolean> r4) {
            androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getSetProgress()
            androidx.compose.ui.semantics.AccessibilityAction r1 = new androidx.compose.ui.semantics.AccessibilityAction
            kotlin.Function r4 = (kotlin.Function) r4
            r1.<init>(r3, r4)
            r2.set(r0, r1)
            return
    }

    public static /* synthetic */ void setProgress$default(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0, java.lang.String r1, kotlin.jvm.functions.Function1 r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            setProgress(r0, r1, r2)
            return
    }

    public static final void setProgressBarRangeInfo(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3, androidx.compose.ui.semantics.ProgressBarRangeInfo r4) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getProgressBarRangeInfo()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 1
            r1 = r1[r2]
            r0.setValue(r3, r1, r4)
            return
    }

    /* renamed from: setRole-kuIjeqM  reason: not valid java name */
    public static final void m5613setRolekuIjeqM(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3, int r4) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getRole()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 12
            r1 = r1[r2]
            androidx.compose.ui.semantics.Role r4 = androidx.compose.ui.semantics.Role.m5587boximpl(r4)
            r0.setValue(r3, r1, r4)
            return
    }

    public static final void setSelected(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3, boolean r4) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getSelected()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 19
            r1 = r1[r2]
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r0.setValue(r3, r1, r4)
            return
    }

    public static final void setSelection(androidx.compose.ui.semantics.SemanticsPropertyReceiver r2, java.lang.String r3, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super java.lang.Integer, ? super java.lang.Boolean, java.lang.Boolean> r4) {
            androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getSetSelection()
            androidx.compose.ui.semantics.AccessibilityAction r1 = new androidx.compose.ui.semantics.AccessibilityAction
            kotlin.Function r4 = (kotlin.Function) r4
            r1.<init>(r3, r4)
            r2.set(r0, r1)
            return
    }

    public static /* synthetic */ void setSelection$default(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0, java.lang.String r1, kotlin.jvm.functions.Function3 r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            setSelection(r0, r1, r2)
            return
    }

    public static final void setShowingTextSubstitution(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3, boolean r4) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getIsShowingTextSubstitution()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 15
            r1 = r1[r2]
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r0.setValue(r3, r1, r4)
            return
    }

    public static final void setStateDescription(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3, java.lang.String r4) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getStateDescription()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 0
            r1 = r1[r2]
            r0.setValue(r3, r1, r4)
            return
    }

    public static final void setTestTag(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3, java.lang.String r4) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getTestTag()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 13
            r1 = r1[r2]
            r0.setValue(r3, r1, r4)
            return
    }

    public static final void setText(androidx.compose.ui.semantics.SemanticsPropertyReceiver r1, androidx.compose.ui.text.AnnotatedString r2) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getText()
            java.util.List r2 = kotlin.collections.CollectionsKt.listOf(r2)
            r1.set(r0, r2)
            return
    }

    public static final void setText(androidx.compose.ui.semantics.SemanticsPropertyReceiver r2, java.lang.String r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.AnnotatedString, java.lang.Boolean> r4) {
            androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getSetText()
            androidx.compose.ui.semantics.AccessibilityAction r1 = new androidx.compose.ui.semantics.AccessibilityAction
            kotlin.Function r4 = (kotlin.Function) r4
            r1.<init>(r3, r4)
            r2.set(r0, r1)
            return
    }

    public static /* synthetic */ void setText$default(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0, java.lang.String r1, kotlin.jvm.functions.Function1 r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            setText(r0, r1, r2)
            return
    }

    /* renamed from: setTextSelectionRange-FDrldGo  reason: not valid java name */
    public static final void m5614setTextSelectionRangeFDrldGo(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3, long r4) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getTextSelectionRange()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 17
            r1 = r1[r2]
            androidx.compose.ui.text.TextRange r4 = androidx.compose.ui.text.TextRange.m5772boximpl(r4)
            r0.setValue(r3, r1, r4)
            return
    }

    public static final void setTextSubstitution(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3, androidx.compose.ui.text.AnnotatedString r4) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getTextSubstitution()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 14
            r1 = r1[r2]
            r0.setValue(r3, r1, r4)
            return
    }

    public static final void setTextSubstitution(androidx.compose.ui.semantics.SemanticsPropertyReceiver r2, java.lang.String r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.AnnotatedString, java.lang.Boolean> r4) {
            androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getSetTextSubstitution()
            androidx.compose.ui.semantics.AccessibilityAction r1 = new androidx.compose.ui.semantics.AccessibilityAction
            kotlin.Function r4 = (kotlin.Function) r4
            r1.<init>(r3, r4)
            r2.set(r0, r1)
            return
    }

    public static /* synthetic */ void setTextSubstitution$default(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0, java.lang.String r1, kotlin.jvm.functions.Function1 r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            setTextSubstitution(r0, r1, r2)
            return
    }

    public static final void setToggleableState(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3, androidx.compose.ui.state.ToggleableState r4) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getToggleableState()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 22
            r1 = r1[r2]
            r0.setValue(r3, r1, r4)
            return
    }

    public static final void setTraversalGroup(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3, boolean r4) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getIsTraversalGroup()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 6
            r1 = r1[r2]
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r0.setValue(r3, r1, r4)
            return
    }

    public static final void setTraversalIndex(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3, float r4) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getTraversalIndex()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 9
            r1 = r1[r2]
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            r0.setValue(r3, r1, r4)
            return
    }

    public static final void setVerticalScrollAxisRange(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3, androidx.compose.ui.semantics.ScrollAxisRange r4) {
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getVerticalScrollAxisRange()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsPropertiesKt.$$delegatedProperties
            r2 = 11
            r1 = r1[r2]
            r0.setValue(r3, r1, r4)
            return
    }

    public static final void showTextSubstitution(androidx.compose.ui.semantics.SemanticsPropertyReceiver r2, java.lang.String r3, kotlin.jvm.functions.Function1<? super java.lang.Boolean, java.lang.Boolean> r4) {
            androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getShowTextSubstitution()
            androidx.compose.ui.semantics.AccessibilityAction r1 = new androidx.compose.ui.semantics.AccessibilityAction
            kotlin.Function r4 = (kotlin.Function) r4
            r1.<init>(r3, r4)
            r2.set(r0, r1)
            return
    }

    public static /* synthetic */ void showTextSubstitution$default(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0, java.lang.String r1, kotlin.jvm.functions.Function1 r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            showTextSubstitution(r0, r1, r2)
            return
    }

    private static final <T> T throwSemanticsGetNotSupported() {
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "You cannot retrieve a semantics property directly - use one of the SemanticsConfiguration.getOr* methods instead"
            r0.<init>(r1)
            throw r0
    }
}
