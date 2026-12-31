package androidx.compose.ui.node;
/* compiled from: LayoutNode.kt */
@kotlin.Metadata(d1 = {"\u0000Î\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\bH\b\u0000\u0018\u0000 ñ\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007:\bñ\u0002ò\u0002ó\u0002ô\u0002B\u0019\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0013\u0010ç\u0001\u001a\u00030·\u00012\u0007\u0010¨\u0001\u001a\u00020\u0019H\u0002J\u001a\u0010è\u0001\u001a\u00030·\u00012\b\u0010Á\u0001\u001a\u00030¶\u0001H\u0000¢\u0006\u0003\bé\u0001J\u0010\u0010ê\u0001\u001a\u00030·\u0001H\u0000¢\u0006\u0003\bë\u0001J\n\u0010ì\u0001\u001a\u00030·\u0001H\u0002J\u0014\u0010í\u0001\u001a\u00030î\u00012\b\b\u0002\u0010K\u001a\u00020\u000bH\u0002J\u0010\u0010ï\u0001\u001a\u00030·\u0001H\u0000¢\u0006\u0003\bð\u0001J\u0010\u0010ñ\u0001\u001a\u00030·\u0001H\u0000¢\u0006\u0003\bò\u0001J&\u0010ó\u0001\u001a\u00030·\u00012\b\u0010ô\u0001\u001a\u00030õ\u00012\n\u0010ö\u0001\u001a\u0005\u0018\u00010÷\u0001H\u0000¢\u0006\u0003\bø\u0001J\"\u0010ù\u0001\u001a\u00030·\u00012\u0015\u0010ú\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0005\u0012\u00030·\u00010µ\u0001H\u0086\bJ(\u0010û\u0001\u001a\u00030·\u00012\u001b\u0010ú\u0001\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0000\u0012\u0005\u0012\u00030·\u00010ü\u0001H\u0086\bJ)\u0010ý\u0001\u001a\u00030·\u00012\u0016\u0010ú\u0001\u001a\u0011\u0012\u0005\u0012\u00030þ\u0001\u0012\u0005\u0012\u00030·\u00010µ\u0001H\u0080\b¢\u0006\u0003\bÿ\u0001J(\u0010\u0080\u0002\u001a\u00030·\u00012\u0015\u0010ú\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0005\u0012\u00030·\u00010µ\u0001H\u0080\b¢\u0006\u0003\b\u0081\u0002J\n\u0010\u0082\u0002\u001a\u00030·\u0001H\u0016J\u0013\u0010\u0083\u0002\u001a\f\u0018\u00010\u0084\u0002j\u0005\u0018\u0001`\u0085\u0002H\u0017J\u0010\u0010\u0086\u0002\u001a\t\u0012\u0005\u0012\u00030\u0087\u00020(H\u0016J\t\u0010\u0088\u0002\u001a\u00020eH\u0002J@\u0010\u0089\u0002\u001a\u00030·\u00012\b\u0010\u008a\u0002\u001a\u00030\u008b\u00022\b\u0010\u008c\u0002\u001a\u00030\u008d\u00022\t\b\u0002\u0010\u008e\u0002\u001a\u00020\t2\t\b\u0002\u0010\u008f\u0002\u001a\u00020\tH\u0000ø\u0001\u0000¢\u0006\u0006\b\u0090\u0002\u0010\u0091\u0002J@\u0010\u0092\u0002\u001a\u00030·\u00012\b\u0010\u008a\u0002\u001a\u00030\u008b\u00022\b\u0010\u0093\u0002\u001a\u00030\u008d\u00022\t\b\u0002\u0010\u008e\u0002\u001a\u00020\t2\t\b\u0002\u0010\u008f\u0002\u001a\u00020\tH\u0000ø\u0001\u0000¢\u0006\u0006\b\u0094\u0002\u0010\u0091\u0002J!\u0010T\u001a\u00030·\u00012\u000f\u0010ú\u0001\u001a\n\u0012\u0005\u0012\u00030·\u00010\u0095\u0002H\u0080\b¢\u0006\u0003\b\u0096\u0002J\"\u0010\u0097\u0002\u001a\u00030·\u00012\u0007\u0010\u0098\u0002\u001a\u00020\u000b2\u0007\u0010\u0099\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0003\b\u009a\u0002J\n\u0010\u009b\u0002\u001a\u00030·\u0001H\u0002J\u0010\u0010\u009c\u0002\u001a\u00030·\u0001H\u0000¢\u0006\u0003\b\u009d\u0002J\u0010\u0010\u009e\u0002\u001a\u00030·\u0001H\u0000¢\u0006\u0003\b\u009f\u0002J\u0010\u0010 \u0002\u001a\u00030·\u0001H\u0000¢\u0006\u0003\b¡\u0002J\u0010\u0010¢\u0002\u001a\u00030·\u0001H\u0000¢\u0006\u0003\b£\u0002J\u0010\u0010¤\u0002\u001a\u00030·\u0001H\u0000¢\u0006\u0003\b¥\u0002J\u0010\u0010¦\u0002\u001a\u00030·\u0001H\u0000¢\u0006\u0003\b§\u0002J\u0013\u0010¨\u0002\u001a\u00030·\u00012\t\b\u0002\u0010©\u0002\u001a\u00020\tJ\n\u0010ª\u0002\u001a\u00030·\u0001H\u0002J \u0010«\u0002\u001a\u00020\t2\f\b\u0002\u0010¬\u0002\u001a\u0005\u0018\u00010\u00ad\u0002H\u0000ø\u0001\u0000¢\u0006\u0003\b®\u0002J\u0010\u0010¯\u0002\u001a\u00030·\u0001H\u0000¢\u0006\u0003\b°\u0002J\u0010\u0010±\u0002\u001a\u00030·\u0001H\u0000¢\u0006\u0003\b²\u0002J\u0010\u0010³\u0002\u001a\u00030·\u0001H\u0000¢\u0006\u0003\b´\u0002J\u0010\u0010µ\u0002\u001a\u00030·\u0001H\u0000¢\u0006\u0003\b¶\u0002J\u0010\u0010·\u0002\u001a\u00030·\u0001H\u0000¢\u0006\u0003\b¸\u0002J\u0010\u0010¹\u0002\u001a\u00020\u000b2\u0007\u0010Ý\u0001\u001a\u00020\u000bJ\u000f\u0010º\u0002\u001a\u00020\u000b2\u0006\u0010R\u001a\u00020\u000bJ\u0010\u0010»\u0002\u001a\u00020\u000b2\u0007\u0010Ý\u0001\u001a\u00020\u000bJ\u000f\u0010¼\u0002\u001a\u00020\u000b2\u0006\u0010R\u001a\u00020\u000bJ\u0010\u0010½\u0002\u001a\u00020\u000b2\u0007\u0010Ý\u0001\u001a\u00020\u000bJ\u000f\u0010¾\u0002\u001a\u00020\u000b2\u0006\u0010R\u001a\u00020\u000bJ\u0010\u0010¿\u0002\u001a\u00020\u000b2\u0007\u0010Ý\u0001\u001a\u00020\u000bJ\u000f\u0010À\u0002\u001a\u00020\u000b2\u0006\u0010R\u001a\u00020\u000bJ+\u0010Á\u0002\u001a\u00030·\u00012\u0007\u0010Â\u0002\u001a\u00020\u000b2\u0007\u0010Ã\u0002\u001a\u00020\u000b2\u0007\u0010Ä\u0002\u001a\u00020\u000bH\u0000¢\u0006\u0003\bÅ\u0002J\u0013\u0010Æ\u0002\u001a\u00030·\u00012\u0007\u0010Ç\u0002\u001a\u00020\u0000H\u0002J\n\u0010È\u0002\u001a\u00030·\u0001H\u0016J\n\u0010É\u0002\u001a\u00030·\u0001H\u0002J\n\u0010Ê\u0002\u001a\u00030·\u0001H\u0016J\n\u0010Ë\u0002\u001a\u00030·\u0001H\u0016J\n\u0010Ì\u0002\u001a\u00030·\u0001H\u0016J\u0010\u0010Í\u0002\u001a\u00030·\u0001H\u0000¢\u0006\u0003\bÎ\u0002J\"\u0010Ï\u0002\u001a\u00030·\u00012\u0007\u0010Ð\u0002\u001a\u00020\u000b2\u0007\u0010Ñ\u0002\u001a\u00020\u000bH\u0000¢\u0006\u0003\bÒ\u0002J\n\u0010Ó\u0002\u001a\u00030·\u0001H\u0002J \u0010Ô\u0002\u001a\u00020\t2\f\b\u0002\u0010¬\u0002\u001a\u0005\u0018\u00010\u00ad\u0002H\u0000ø\u0001\u0000¢\u0006\u0003\bÕ\u0002J\u0010\u0010Ö\u0002\u001a\u00030·\u0001H\u0000¢\u0006\u0003\b×\u0002J\"\u0010Ø\u0002\u001a\u00030·\u00012\u0007\u0010\u0098\u0002\u001a\u00020\u000b2\u0007\u0010Ä\u0002\u001a\u00020\u000bH\u0000¢\u0006\u0003\bÙ\u0002J\u0010\u0010Ú\u0002\u001a\u00030·\u0001H\u0000¢\u0006\u0003\bÛ\u0002J\u001b\u0010Ü\u0002\u001a\u00030·\u00012\t\b\u0002\u0010Ý\u0002\u001a\u00020\tH\u0000¢\u0006\u0003\bÞ\u0002J1\u0010ß\u0002\u001a\u00030·\u00012\t\b\u0002\u0010Ý\u0002\u001a\u00020\t2\t\b\u0002\u0010à\u0002\u001a\u00020\t2\t\b\u0002\u0010á\u0002\u001a\u00020\tH\u0000¢\u0006\u0003\bâ\u0002J\u001b\u0010ã\u0002\u001a\u00030·\u00012\t\b\u0002\u0010Ý\u0002\u001a\u00020\tH\u0000¢\u0006\u0003\bä\u0002J1\u0010å\u0002\u001a\u00030·\u00012\t\b\u0002\u0010Ý\u0002\u001a\u00020\t2\t\b\u0002\u0010à\u0002\u001a\u00020\t2\t\b\u0002\u0010á\u0002\u001a\u00020\tH\u0000¢\u0006\u0003\bæ\u0002J\u0019\u0010ç\u0002\u001a\u00030·\u00012\u0007\u0010è\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0003\bé\u0002J\n\u0010ê\u0002\u001a\u00030·\u0001H\u0002J\u0010\u0010ë\u0002\u001a\u00030·\u0001H\u0000¢\u0006\u0003\bì\u0002J\t\u0010í\u0002\u001a\u00020\tH\u0002J\n\u0010î\u0002\u001a\u00030î\u0001H\u0016J\u0010\u0010ï\u0002\u001a\u00030·\u0001H\u0000¢\u0006\u0003\bð\u0002R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00000\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00000\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00000\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001eR$\u0010!\u001a\u00020\t8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u001e\"\u0004\b%\u0010&R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020)0(8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b-\u0010+R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00000(8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b/\u0010+R\u0016\u00100\u001a\u0004\u0018\u00010\u00128@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R,\u00104\u001a\u00020\u000b2\u0006\u00103\u001a\u00020\u000b8W@WX\u0097\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b5\u0010#\u001a\u0004\b6\u00107\"\u0004\b8\u00109R$\u0010<\u001a\u00020;2\u0006\u0010:\u001a\u00020;@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0014\u0010A\u001a\u00020B8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR$\u0010F\u001a\u00020E2\u0006\u0010:\u001a\u00020E@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u001a\u0010K\u001a\u00020\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u00107\"\u0004\bM\u00109R\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00000(8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bO\u0010+R\u0014\u0010P\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010\u001eR\u0014\u0010R\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bS\u00107R\u000e\u0010T\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010U\u001a\u00020\u00178@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bV\u0010WR\u0016\u0010X\u001a\u0004\u0018\u00010\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bY\u0010WR\u001a\u0010Z\u001a\u00020\tX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010\u001e\"\u0004\b\\\u0010&R\"\u0010]\u001a\n\u0018\u00010^j\u0004\u0018\u0001`_X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\u0010\u0010d\u001a\u0004\u0018\u00010eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010f\u001a\u00020gX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\u0014\u0010l\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bl\u0010\u001eR\u001e\u0010m\u001a\u00020\t2\u0006\u00103\u001a\u00020\t@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\bm\u0010\u001eR\u0014\u0010n\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bn\u0010\u001eR\u0011\u0010o\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bo\u0010\u001eR\u0013\u0010p\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\bp\u0010qR\u0014\u0010r\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\br\u0010\u001eR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010s\u001a\u00020\tX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u0010\u001e\"\u0004\bu\u0010&R\u0014\u0010v\u001a\u00020wX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bx\u0010yR$\u0010{\u001a\u00020z2\u0006\u0010:\u001a\u00020z@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR\u0016\u0010\u0080\u0001\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0081\u0001\u0010\u001eR\u0018\u0010\u0082\u0001\u001a\u00030\u0083\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0016\u0010\u0086\u0001\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0087\u0001\u0010\u001eR\u0016\u0010\u0088\u0001\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0089\u0001\u0010\u001eR\u001e\u0010\u008a\u0001\u001a\t\u0018\u00010\u008b\u0001R\u00020w8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R.\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u00002\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u0000@BX\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0018\u0010\u0094\u0001\u001a\u00030\u0095\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001c\u0010\u0098\u0001\u001a\u00070\u0099\u0001R\u00020w8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001R\u0016\u0010\u009c\u0001\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u009d\u0001\u0010\u001eR+\u0010\u009f\u0001\u001a\u00030\u009e\u00012\u0007\u0010:\u001a\u00030\u009e\u0001@VX\u0096\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b \u0001\u0010¡\u0001\"\u0006\b¢\u0001\u0010£\u0001R\u0016\u0010¤\u0001\u001a\u00020g8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b¥\u0001\u0010iR\u0016\u0010¦\u0001\u001a\u00020g8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b§\u0001\u0010iR)\u0010¨\u0001\u001a\u00020\u00192\u0006\u0010:\u001a\u00020\u00198V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b©\u0001\u0010ª\u0001\"\u0006\b«\u0001\u0010¬\u0001R\u001d\u0010\u00ad\u0001\u001a\u00020\tX\u0080\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b®\u0001\u0010\u001e\"\u0005\b¯\u0001\u0010&R\u0018\u0010°\u0001\u001a\u00030±\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b²\u0001\u0010³\u0001R0\u0010´\u0001\u001a\u0013\u0012\u0005\u0012\u00030¶\u0001\u0012\u0005\u0012\u00030·\u0001\u0018\u00010µ\u0001X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b¸\u0001\u0010¹\u0001\"\u0006\bº\u0001\u0010»\u0001R0\u0010¼\u0001\u001a\u0013\u0012\u0005\u0012\u00030¶\u0001\u0012\u0005\u0012\u00030·\u0001\u0018\u00010µ\u0001X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b½\u0001\u0010¹\u0001\"\u0006\b¾\u0001\u0010»\u0001R\u0016\u0010¿\u0001\u001a\u00020\u00178@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bÀ\u0001\u0010WR'\u0010Á\u0001\u001a\u0005\u0018\u00010¶\u00012\t\u00103\u001a\u0005\u0018\u00010¶\u0001@BX\u0080\u000e¢\u0006\n\n\u0000\u001a\u0006\bÂ\u0001\u0010Ã\u0001R\u0019\u0010Ä\u0001\u001a\u0004\u0018\u00010\u00008@X\u0080\u0004¢\u0006\b\u001a\u0006\bÅ\u0001\u0010\u0091\u0001R\u0019\u0010Æ\u0001\u001a\u0004\u0018\u00010\u00048VX\u0096\u0004¢\u0006\b\u001a\u0006\bÇ\u0001\u0010È\u0001R\u0011\u0010É\u0001\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010Ê\u0001\u001a\u00020\u000b8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bË\u0001\u00107R\u000f\u0010Ì\u0001\u001a\u00020gX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u00020\u000bX\u0096\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÍ\u0001\u00107\"\u0005\bÎ\u0001\u00109R\"\u0010Ï\u0001\u001a\u0005\u0018\u00010Ð\u0001X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÑ\u0001\u0010Ò\u0001\"\u0006\bÓ\u0001\u0010Ô\u0001R\u000f\u0010Õ\u0001\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010×\u0001\u001a\u00030Ö\u00012\u0007\u0010:\u001a\u00030Ö\u0001@VX\u0096\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bØ\u0001\u0010Ù\u0001\"\u0006\bÚ\u0001\u0010Û\u0001R\u000f\u0010Ü\u0001\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010Ý\u0001\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÞ\u0001\u00107R\u0018\u0010ß\u0001\u001a\u00030à\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bá\u0001\u0010â\u0001R#\u0010ã\u0001\u001a\b\u0012\u0004\u0012\u00020\u00000\u000e8@X\u0081\u0004¢\u0006\u000e\u0012\u0005\bä\u0001\u0010#\u001a\u0005\bå\u0001\u0010\u0010R\u000f\u0010æ\u0001\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006õ\u0002"}, d2 = {"Landroidx/compose/ui/node/LayoutNode;", "Landroidx/compose/runtime/ComposeNodeLifecycleCallback;", "Landroidx/compose/ui/layout/Remeasurement;", "Landroidx/compose/ui/node/OwnerScope;", "Landroidx/compose/ui/layout/LayoutInfo;", "Landroidx/compose/ui/node/ComposeUiNode;", "Landroidx/compose/ui/node/InteroperableComposeUiNode;", "Landroidx/compose/ui/node/Owner$OnLayoutCompletedListener;", "isVirtual", "", "semanticsId", "", "(ZI)V", "_children", "Landroidx/compose/runtime/collection/MutableVector;", "get_children$ui_release", "()Landroidx/compose/runtime/collection/MutableVector;", "_collapsedSemantics", "Landroidx/compose/ui/semantics/SemanticsConfiguration;", "_foldedChildren", "Landroidx/compose/ui/node/MutableVectorWithMutationTracking;", "_foldedParent", "_innerLayerCoordinator", "Landroidx/compose/ui/node/NodeCoordinator;", "_modifier", "Landroidx/compose/ui/Modifier;", "_unfoldedChildren", "_zSortedChildren", "alignmentLinesRequired", "getAlignmentLinesRequired$ui_release", "()Z", "applyingModifierOnAttach", "getApplyingModifierOnAttach$ui_release", "canMultiMeasure", "getCanMultiMeasure$ui_release$annotations", "()V", "getCanMultiMeasure$ui_release", "setCanMultiMeasure$ui_release", "(Z)V", "childLookaheadMeasurables", "", "Landroidx/compose/ui/layout/Measurable;", "getChildLookaheadMeasurables$ui_release", "()Ljava/util/List;", "childMeasurables", "getChildMeasurables$ui_release", "children", "getChildren$ui_release", "collapsedSemantics", "getCollapsedSemantics$ui_release", "()Landroidx/compose/ui/semantics/SemanticsConfiguration;", "<set-?>", "compositeKeyHash", "getCompositeKeyHash$annotations", "getCompositeKeyHash", "()I", "setCompositeKeyHash", "(I)V", "value", "Landroidx/compose/runtime/CompositionLocalMap;", "compositionLocalMap", "getCompositionLocalMap", "()Landroidx/compose/runtime/CompositionLocalMap;", "setCompositionLocalMap", "(Landroidx/compose/runtime/CompositionLocalMap;)V", "coordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "getCoordinates", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "Landroidx/compose/ui/unit/Density;", "density", "getDensity", "()Landroidx/compose/ui/unit/Density;", "setDensity", "(Landroidx/compose/ui/unit/Density;)V", "depth", "getDepth$ui_release", "setDepth$ui_release", "foldedChildren", "getFoldedChildren$ui_release", "hasFixedInnerContentConstraints", "getHasFixedInnerContentConstraints$ui_release", "height", "getHeight", "ignoreRemeasureRequests", "innerCoordinator", "getInnerCoordinator$ui_release", "()Landroidx/compose/ui/node/NodeCoordinator;", "innerLayerCoordinator", "getInnerLayerCoordinator", "innerLayerCoordinatorIsDirty", "getInnerLayerCoordinatorIsDirty$ui_release", "setInnerLayerCoordinatorIsDirty$ui_release", "interopViewFactoryHolder", "Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "Landroidx/compose/ui/viewinterop/InteropViewFactoryHolder;", "getInteropViewFactoryHolder$ui_release", "()Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "setInteropViewFactoryHolder$ui_release", "(Landroidx/compose/ui/viewinterop/AndroidViewHolder;)V", "intrinsicsPolicy", "Landroidx/compose/ui/node/IntrinsicsPolicy;", "intrinsicsUsageByParent", "Landroidx/compose/ui/node/LayoutNode$UsageByParent;", "getIntrinsicsUsageByParent$ui_release", "()Landroidx/compose/ui/node/LayoutNode$UsageByParent;", "setIntrinsicsUsageByParent$ui_release", "(Landroidx/compose/ui/node/LayoutNode$UsageByParent;)V", "isAttached", "isDeactivated", "isPlaced", "isPlacedByParent", "isPlacedInLookahead", "()Ljava/lang/Boolean;", "isValidOwnerScope", "isVirtualLookaheadRoot", "isVirtualLookaheadRoot$ui_release", "setVirtualLookaheadRoot$ui_release", "layoutDelegate", "Landroidx/compose/ui/node/LayoutNodeLayoutDelegate;", "getLayoutDelegate$ui_release", "()Landroidx/compose/ui/node/LayoutNodeLayoutDelegate;", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "setLayoutDirection", "(Landroidx/compose/ui/unit/LayoutDirection;)V", "layoutPending", "getLayoutPending$ui_release", "layoutState", "Landroidx/compose/ui/node/LayoutNode$LayoutState;", "getLayoutState$ui_release", "()Landroidx/compose/ui/node/LayoutNode$LayoutState;", "lookaheadLayoutPending", "getLookaheadLayoutPending$ui_release", "lookaheadMeasurePending", "getLookaheadMeasurePending$ui_release", "lookaheadPassDelegate", "Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$LookaheadPassDelegate;", "getLookaheadPassDelegate$ui_release", "()Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$LookaheadPassDelegate;", "newRoot", "lookaheadRoot", "getLookaheadRoot$ui_release", "()Landroidx/compose/ui/node/LayoutNode;", "setLookaheadRoot", "(Landroidx/compose/ui/node/LayoutNode;)V", "mDrawScope", "Landroidx/compose/ui/node/LayoutNodeDrawScope;", "getMDrawScope$ui_release", "()Landroidx/compose/ui/node/LayoutNodeDrawScope;", "measurePassDelegate", "Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$MeasurePassDelegate;", "getMeasurePassDelegate$ui_release", "()Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$MeasurePassDelegate;", "measurePending", "getMeasurePending$ui_release", "Landroidx/compose/ui/layout/MeasurePolicy;", "measurePolicy", "getMeasurePolicy", "()Landroidx/compose/ui/layout/MeasurePolicy;", "setMeasurePolicy", "(Landroidx/compose/ui/layout/MeasurePolicy;)V", "measuredByParent", "getMeasuredByParent$ui_release", "measuredByParentInLookahead", "getMeasuredByParentInLookahead$ui_release", "modifier", "getModifier", "()Landroidx/compose/ui/Modifier;", "setModifier", "(Landroidx/compose/ui/Modifier;)V", "needsOnPositionedDispatch", "getNeedsOnPositionedDispatch$ui_release", "setNeedsOnPositionedDispatch$ui_release", "nodes", "Landroidx/compose/ui/node/NodeChain;", "getNodes$ui_release", "()Landroidx/compose/ui/node/NodeChain;", "onAttach", "Lkotlin/Function1;", "Landroidx/compose/ui/node/Owner;", "", "getOnAttach$ui_release", "()Lkotlin/jvm/functions/Function1;", "setOnAttach$ui_release", "(Lkotlin/jvm/functions/Function1;)V", "onDetach", "getOnDetach$ui_release", "setOnDetach$ui_release", "outerCoordinator", "getOuterCoordinator$ui_release", "owner", "getOwner$ui_release", "()Landroidx/compose/ui/node/Owner;", "parent", "getParent$ui_release", "parentInfo", "getParentInfo", "()Landroidx/compose/ui/layout/LayoutInfo;", "pendingModifier", "placeOrder", "getPlaceOrder$ui_release", "previousIntrinsicsUsageByParent", "getSemanticsId", "setSemanticsId", "subcompositionsState", "Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState;", "getSubcompositionsState$ui_release", "()Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState;", "setSubcompositionsState$ui_release", "(Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState;)V", "unfoldedVirtualChildrenListDirty", "Landroidx/compose/ui/platform/ViewConfiguration;", "viewConfiguration", "getViewConfiguration", "()Landroidx/compose/ui/platform/ViewConfiguration;", "setViewConfiguration", "(Landroidx/compose/ui/platform/ViewConfiguration;)V", "virtualChildrenCount", "width", "getWidth", "zIndex", "", "getZIndex", "()F", "zSortedChildren", "getZSortedChildren$annotations", "getZSortedChildren", "zSortedChildrenInvalidated", "applyModifier", "attach", "attach$ui_release", "clearSubtreeIntrinsicsUsage", "clearSubtreeIntrinsicsUsage$ui_release", "clearSubtreePlacementIntrinsicsUsage", "debugTreeToString", "", "detach", "detach$ui_release", "dispatchOnPositionedCallbacks", "dispatchOnPositionedCallbacks$ui_release", "draw", "canvas", "Landroidx/compose/ui/graphics/Canvas;", "graphicsLayer", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "draw$ui_release", "forEachChild", "block", "forEachChildIndexed", "Lkotlin/Function2;", "forEachCoordinator", "Landroidx/compose/ui/node/LayoutModifierNodeCoordinator;", "forEachCoordinator$ui_release", "forEachCoordinatorIncludingInner", "forEachCoordinatorIncludingInner$ui_release", "forceRemeasure", "getInteropView", "Landroid/view/View;", "Landroidx/compose/ui/viewinterop/InteropView;", "getModifierInfo", "Landroidx/compose/ui/layout/ModifierInfo;", "getOrCreateIntrinsicsPolicy", "hitTest", "pointerPosition", "Landroidx/compose/ui/geometry/Offset;", "hitTestResult", "Landroidx/compose/ui/node/HitTestResult;", "isTouchEvent", "isInLayer", "hitTest-M_7yMNQ$ui_release", "(JLandroidx/compose/ui/node/HitTestResult;ZZ)V", "hitTestSemantics", "hitSemanticsEntities", "hitTestSemantics-M_7yMNQ$ui_release", "Lkotlin/Function0;", "ignoreRemeasureRequests$ui_release", "insertAt", "index", "instance", "insertAt$ui_release", "invalidateFocusOnAttach", "invalidateLayer", "invalidateLayer$ui_release", "invalidateLayers", "invalidateLayers$ui_release", "invalidateMeasurements", "invalidateMeasurements$ui_release", "invalidateOnPositioned", "invalidateOnPositioned$ui_release", "invalidateParentData", "invalidateParentData$ui_release", "invalidateSemantics", "invalidateSemantics$ui_release", "invalidateSubtree", "isRootOfInvalidation", "invalidateUnfoldedVirtualChildren", "lookaheadRemeasure", "constraints", "Landroidx/compose/ui/unit/Constraints;", "lookaheadRemeasure-_Sx5XlM$ui_release", "lookaheadReplace", "lookaheadReplace$ui_release", "markLayoutPending", "markLayoutPending$ui_release", "markLookaheadLayoutPending", "markLookaheadLayoutPending$ui_release", "markLookaheadMeasurePending", "markLookaheadMeasurePending$ui_release", "markMeasurePending", "markMeasurePending$ui_release", "maxIntrinsicHeight", "maxIntrinsicWidth", "maxLookaheadIntrinsicHeight", "maxLookaheadIntrinsicWidth", "minIntrinsicHeight", "minIntrinsicWidth", "minLookaheadIntrinsicHeight", "minLookaheadIntrinsicWidth", "move", "from", "to", "count", "move$ui_release", "onChildRemoved", "child", "onDeactivate", "onDensityOrLayoutDirectionChanged", "onLayoutComplete", "onRelease", "onReuse", "onZSortedChildrenInvalidated", "onZSortedChildrenInvalidated$ui_release", "place", "x", "y", "place$ui_release", "recreateUnfoldedChildrenIfDirty", "remeasure", "remeasure-_Sx5XlM$ui_release", "removeAll", "removeAll$ui_release", "removeAt", "removeAt$ui_release", "replace", "replace$ui_release", "requestLookaheadRelayout", "forceRequest", "requestLookaheadRelayout$ui_release", "requestLookaheadRemeasure", "scheduleMeasureAndLayout", "invalidateIntrinsics", "requestLookaheadRemeasure$ui_release", "requestRelayout", "requestRelayout$ui_release", "requestRemeasure", "requestRemeasure$ui_release", "rescheduleRemeasureOrRelayout", "it", "rescheduleRemeasureOrRelayout$ui_release", "resetModifierState", "resetSubtreeIntrinsicsUsage", "resetSubtreeIntrinsicsUsage$ui_release", "shouldInvalidateParentLayer", "toString", "updateChildrenIfDirty", "updateChildrenIfDirty$ui_release", "Companion", "LayoutState", "NoIntrinsicsMeasurePolicy", "UsageByParent", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LayoutNode implements androidx.compose.runtime.ComposeNodeLifecycleCallback, androidx.compose.ui.layout.Remeasurement, androidx.compose.ui.node.OwnerScope, androidx.compose.ui.layout.LayoutInfo, androidx.compose.ui.node.ComposeUiNode, androidx.compose.ui.node.InteroperableComposeUiNode, androidx.compose.ui.node.Owner.OnLayoutCompletedListener {
    public static final int $stable = 0;
    public static final androidx.compose.ui.node.LayoutNode.Companion Companion = null;
    private static final kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode> Constructor = null;
    private static final androidx.compose.ui.platform.ViewConfiguration DummyViewConfiguration = null;
    private static final androidx.compose.ui.node.LayoutNode.NoIntrinsicsMeasurePolicy ErrorMeasurePolicy = null;
    public static final int NotPlacedPlaceOrder = Integer.MAX_VALUE;
    private static final java.util.Comparator<androidx.compose.ui.node.LayoutNode> ZComparator = null;
    private androidx.compose.ui.semantics.SemanticsConfiguration _collapsedSemantics;
    private final androidx.compose.ui.node.MutableVectorWithMutationTracking<androidx.compose.ui.node.LayoutNode> _foldedChildren;
    private androidx.compose.ui.node.LayoutNode _foldedParent;
    private androidx.compose.ui.node.NodeCoordinator _innerLayerCoordinator;
    private androidx.compose.ui.Modifier _modifier;
    private androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.LayoutNode> _unfoldedChildren;
    private final androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.LayoutNode> _zSortedChildren;
    private boolean canMultiMeasure;
    private int compositeKeyHash;
    private androidx.compose.runtime.CompositionLocalMap compositionLocalMap;
    private androidx.compose.ui.unit.Density density;
    private int depth;
    private boolean ignoreRemeasureRequests;
    private boolean innerLayerCoordinatorIsDirty;
    private androidx.compose.ui.viewinterop.AndroidViewHolder interopViewFactoryHolder;
    private androidx.compose.ui.node.IntrinsicsPolicy intrinsicsPolicy;
    private androidx.compose.ui.node.LayoutNode.UsageByParent intrinsicsUsageByParent;
    private boolean isDeactivated;
    private final boolean isVirtual;
    private boolean isVirtualLookaheadRoot;
    private final androidx.compose.ui.node.LayoutNodeLayoutDelegate layoutDelegate;
    private androidx.compose.ui.unit.LayoutDirection layoutDirection;
    private androidx.compose.ui.node.LayoutNode lookaheadRoot;
    private androidx.compose.ui.layout.MeasurePolicy measurePolicy;
    private boolean needsOnPositionedDispatch;
    private final androidx.compose.ui.node.NodeChain nodes;
    private kotlin.jvm.functions.Function1<? super androidx.compose.ui.node.Owner, kotlin.Unit> onAttach;
    private kotlin.jvm.functions.Function1<? super androidx.compose.ui.node.Owner, kotlin.Unit> onDetach;
    private androidx.compose.ui.node.Owner owner;
    private androidx.compose.ui.Modifier pendingModifier;
    private androidx.compose.ui.node.LayoutNode.UsageByParent previousIntrinsicsUsageByParent;
    private int semanticsId;
    private androidx.compose.ui.layout.LayoutNodeSubcompositionsState subcompositionsState;
    private boolean unfoldedVirtualChildrenListDirty;
    private androidx.compose.ui.platform.ViewConfiguration viewConfiguration;
    private int virtualChildrenCount;
    private boolean zSortedChildrenInvalidated;

    /* compiled from: LayoutNode.kt */
    @kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u000fX\u0080T¢\u0006\b\n\u0000\u0012\u0004\b\u0010\u0010\u0002R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/node/LayoutNode$Companion;", "", "()V", "Constructor", "Lkotlin/Function0;", "Landroidx/compose/ui/node/LayoutNode;", "getConstructor$ui_release", "()Lkotlin/jvm/functions/Function0;", "DummyViewConfiguration", "Landroidx/compose/ui/platform/ViewConfiguration;", "getDummyViewConfiguration$ui_release", "()Landroidx/compose/ui/platform/ViewConfiguration;", "ErrorMeasurePolicy", "Landroidx/compose/ui/node/LayoutNode$NoIntrinsicsMeasurePolicy;", "NotPlacedPlaceOrder", "", "getNotPlacedPlaceOrder$ui_release$annotations", "ZComparator", "Ljava/util/Comparator;", "getZComparator$ui_release", "()Ljava/util/Comparator;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public static /* synthetic */ void getNotPlacedPlaceOrder$ui_release$annotations() {
                return
        }

        public final kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode> getConstructor$ui_release() {
                r1 = this;
                kotlin.jvm.functions.Function0 r0 = androidx.compose.ui.node.LayoutNode.access$getConstructor$cp()
                return r0
        }

        public final androidx.compose.ui.platform.ViewConfiguration getDummyViewConfiguration$ui_release() {
                r1 = this;
                androidx.compose.ui.platform.ViewConfiguration r0 = androidx.compose.ui.node.LayoutNode.access$getDummyViewConfiguration$cp()
                return r0
        }

        public final java.util.Comparator<androidx.compose.ui.node.LayoutNode> getZComparator$ui_release() {
                r1 = this;
                java.util.Comparator r0 = androidx.compose.ui.node.LayoutNode.access$getZComparator$cp()
                return r0
        }
    }

    /* compiled from: LayoutNode.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/ui/node/LayoutNode$LayoutState;", "", "(Ljava/lang/String;I)V", "Measuring", "LookaheadMeasuring", "LayingOut", "LookaheadLayingOut", "Idle", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public enum LayoutState extends java.lang.Enum<androidx.compose.ui.node.LayoutNode.LayoutState> {
        private static final /* synthetic */ androidx.compose.ui.node.LayoutNode.LayoutState[] $VALUES = null;
        public static final androidx.compose.ui.node.LayoutNode.LayoutState Idle = null;
        public static final androidx.compose.ui.node.LayoutNode.LayoutState LayingOut = null;
        public static final androidx.compose.ui.node.LayoutNode.LayoutState LookaheadLayingOut = null;
        public static final androidx.compose.ui.node.LayoutNode.LayoutState LookaheadMeasuring = null;
        public static final androidx.compose.ui.node.LayoutNode.LayoutState Measuring = null;

        private static final /* synthetic */ androidx.compose.ui.node.LayoutNode.LayoutState[] $values() {
                androidx.compose.ui.node.LayoutNode$LayoutState r0 = androidx.compose.ui.node.LayoutNode.LayoutState.Measuring
                androidx.compose.ui.node.LayoutNode$LayoutState r1 = androidx.compose.ui.node.LayoutNode.LayoutState.LookaheadMeasuring
                androidx.compose.ui.node.LayoutNode$LayoutState r2 = androidx.compose.ui.node.LayoutNode.LayoutState.LayingOut
                androidx.compose.ui.node.LayoutNode$LayoutState r3 = androidx.compose.ui.node.LayoutNode.LayoutState.LookaheadLayingOut
                androidx.compose.ui.node.LayoutNode$LayoutState r4 = androidx.compose.ui.node.LayoutNode.LayoutState.Idle
                androidx.compose.ui.node.LayoutNode$LayoutState[] r0 = new androidx.compose.ui.node.LayoutNode.LayoutState[]{r0, r1, r2, r3, r4}
                return r0
        }

        static {
                androidx.compose.ui.node.LayoutNode$LayoutState r0 = new androidx.compose.ui.node.LayoutNode$LayoutState
                java.lang.String r1 = "Measuring"
                r2 = 0
                r0.<init>(r1, r2)
                androidx.compose.ui.node.LayoutNode.LayoutState.Measuring = r0
                androidx.compose.ui.node.LayoutNode$LayoutState r0 = new androidx.compose.ui.node.LayoutNode$LayoutState
                java.lang.String r1 = "LookaheadMeasuring"
                r2 = 1
                r0.<init>(r1, r2)
                androidx.compose.ui.node.LayoutNode.LayoutState.LookaheadMeasuring = r0
                androidx.compose.ui.node.LayoutNode$LayoutState r0 = new androidx.compose.ui.node.LayoutNode$LayoutState
                java.lang.String r1 = "LayingOut"
                r2 = 2
                r0.<init>(r1, r2)
                androidx.compose.ui.node.LayoutNode.LayoutState.LayingOut = r0
                androidx.compose.ui.node.LayoutNode$LayoutState r0 = new androidx.compose.ui.node.LayoutNode$LayoutState
                java.lang.String r1 = "LookaheadLayingOut"
                r2 = 3
                r0.<init>(r1, r2)
                androidx.compose.ui.node.LayoutNode.LayoutState.LookaheadLayingOut = r0
                androidx.compose.ui.node.LayoutNode$LayoutState r0 = new androidx.compose.ui.node.LayoutNode$LayoutState
                java.lang.String r1 = "Idle"
                r2 = 4
                r0.<init>(r1, r2)
                androidx.compose.ui.node.LayoutNode.LayoutState.Idle = r0
                androidx.compose.ui.node.LayoutNode$LayoutState[] r0 = $values()
                androidx.compose.ui.node.LayoutNode.LayoutState.$VALUES = r0
                return
        }

        LayoutState(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static androidx.compose.ui.node.LayoutNode.LayoutState valueOf(java.lang.String r1) {
                java.lang.Class<androidx.compose.ui.node.LayoutNode$LayoutState> r0 = androidx.compose.ui.node.LayoutNode.LayoutState.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                androidx.compose.ui.node.LayoutNode$LayoutState r1 = (androidx.compose.ui.node.LayoutNode.LayoutState) r1
                return r1
        }

        public static androidx.compose.ui.node.LayoutNode.LayoutState[] values() {
                androidx.compose.ui.node.LayoutNode$LayoutState[] r0 = androidx.compose.ui.node.LayoutNode.LayoutState.$VALUES
                java.lang.Object r0 = r0.clone()
                androidx.compose.ui.node.LayoutNode$LayoutState[] r0 = (androidx.compose.ui.node.LayoutNode.LayoutState[]) r0
                return r0
        }
    }

    /* compiled from: LayoutNode.kt */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b \u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\"\u0010\u0005\u001a\u00020\u0006*\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\"\u0010\r\u001a\u00020\u0006*\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000e\u001a\u00020\fH\u0016J\"\u0010\u000f\u001a\u00020\u0006*\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\"\u0010\u0010\u001a\u00020\u0006*\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000e\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/node/LayoutNode$NoIntrinsicsMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "error", "", "(Ljava/lang/String;)V", "maxIntrinsicHeight", "", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "width", "", "maxIntrinsicWidth", "height", "minIntrinsicHeight", "minIntrinsicWidth", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static abstract class NoIntrinsicsMeasurePolicy implements androidx.compose.ui.layout.MeasurePolicy {
        public static final int $stable = 0;
        private final java.lang.String error;

        static {
                return
        }

        public NoIntrinsicsMeasurePolicy(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.error = r1
                return
        }

        @Override // androidx.compose.ui.layout.MeasurePolicy
        public /* bridge */ /* synthetic */ int maxIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r1, java.util.List r2, int r3) {
                r0 = this;
                java.lang.Void r1 = r0.m5333maxIntrinsicHeight(r1, r2, r3)
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                return r1
        }

        /* renamed from: maxIntrinsicHeight  reason: collision with other method in class */
        public java.lang.Void m5333maxIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r1, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r2, int r3) {
                r0 = this;
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = r0.error
                java.lang.String r2 = r2.toString()
                r1.<init>(r2)
                throw r1
        }

        @Override // androidx.compose.ui.layout.MeasurePolicy
        public /* bridge */ /* synthetic */ int maxIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r1, java.util.List r2, int r3) {
                r0 = this;
                java.lang.Void r1 = r0.m5334maxIntrinsicWidth(r1, r2, r3)
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                return r1
        }

        /* renamed from: maxIntrinsicWidth  reason: collision with other method in class */
        public java.lang.Void m5334maxIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r1, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r2, int r3) {
                r0 = this;
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = r0.error
                java.lang.String r2 = r2.toString()
                r1.<init>(r2)
                throw r1
        }

        @Override // androidx.compose.ui.layout.MeasurePolicy
        public /* bridge */ /* synthetic */ int minIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r1, java.util.List r2, int r3) {
                r0 = this;
                java.lang.Void r1 = r0.m5335minIntrinsicHeight(r1, r2, r3)
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                return r1
        }

        /* renamed from: minIntrinsicHeight  reason: collision with other method in class */
        public java.lang.Void m5335minIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r1, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r2, int r3) {
                r0 = this;
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = r0.error
                java.lang.String r2 = r2.toString()
                r1.<init>(r2)
                throw r1
        }

        @Override // androidx.compose.ui.layout.MeasurePolicy
        public /* bridge */ /* synthetic */ int minIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r1, java.util.List r2, int r3) {
                r0 = this;
                java.lang.Void r1 = r0.m5336minIntrinsicWidth(r1, r2, r3)
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                return r1
        }

        /* renamed from: minIntrinsicWidth  reason: collision with other method in class */
        public java.lang.Void m5336minIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r1, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r2, int r3) {
                r0 = this;
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = r0.error
                java.lang.String r2 = r2.toString()
                r1.<init>(r2)
                throw r1
        }
    }

    /* compiled from: LayoutNode.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/ui/node/LayoutNode$UsageByParent;", "", "(Ljava/lang/String;I)V", "InMeasureBlock", "InLayoutBlock", "NotUsed", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public enum UsageByParent extends java.lang.Enum<androidx.compose.ui.node.LayoutNode.UsageByParent> {
        private static final /* synthetic */ androidx.compose.ui.node.LayoutNode.UsageByParent[] $VALUES = null;
        public static final androidx.compose.ui.node.LayoutNode.UsageByParent InLayoutBlock = null;
        public static final androidx.compose.ui.node.LayoutNode.UsageByParent InMeasureBlock = null;
        public static final androidx.compose.ui.node.LayoutNode.UsageByParent NotUsed = null;

        private static final /* synthetic */ androidx.compose.ui.node.LayoutNode.UsageByParent[] $values() {
                androidx.compose.ui.node.LayoutNode$UsageByParent r0 = androidx.compose.ui.node.LayoutNode.UsageByParent.InMeasureBlock
                androidx.compose.ui.node.LayoutNode$UsageByParent r1 = androidx.compose.ui.node.LayoutNode.UsageByParent.InLayoutBlock
                androidx.compose.ui.node.LayoutNode$UsageByParent r2 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
                androidx.compose.ui.node.LayoutNode$UsageByParent[] r0 = new androidx.compose.ui.node.LayoutNode.UsageByParent[]{r0, r1, r2}
                return r0
        }

        static {
                androidx.compose.ui.node.LayoutNode$UsageByParent r0 = new androidx.compose.ui.node.LayoutNode$UsageByParent
                java.lang.String r1 = "InMeasureBlock"
                r2 = 0
                r0.<init>(r1, r2)
                androidx.compose.ui.node.LayoutNode.UsageByParent.InMeasureBlock = r0
                androidx.compose.ui.node.LayoutNode$UsageByParent r0 = new androidx.compose.ui.node.LayoutNode$UsageByParent
                java.lang.String r1 = "InLayoutBlock"
                r2 = 1
                r0.<init>(r1, r2)
                androidx.compose.ui.node.LayoutNode.UsageByParent.InLayoutBlock = r0
                androidx.compose.ui.node.LayoutNode$UsageByParent r0 = new androidx.compose.ui.node.LayoutNode$UsageByParent
                java.lang.String r1 = "NotUsed"
                r2 = 2
                r0.<init>(r1, r2)
                androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed = r0
                androidx.compose.ui.node.LayoutNode$UsageByParent[] r0 = $values()
                androidx.compose.ui.node.LayoutNode.UsageByParent.$VALUES = r0
                return
        }

        UsageByParent(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static androidx.compose.ui.node.LayoutNode.UsageByParent valueOf(java.lang.String r1) {
                java.lang.Class<androidx.compose.ui.node.LayoutNode$UsageByParent> r0 = androidx.compose.ui.node.LayoutNode.UsageByParent.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                androidx.compose.ui.node.LayoutNode$UsageByParent r1 = (androidx.compose.ui.node.LayoutNode.UsageByParent) r1
                return r1
        }

        public static androidx.compose.ui.node.LayoutNode.UsageByParent[] values() {
                androidx.compose.ui.node.LayoutNode$UsageByParent[] r0 = androidx.compose.ui.node.LayoutNode.UsageByParent.$VALUES
                java.lang.Object r0 = r0.clone()
                androidx.compose.ui.node.LayoutNode$UsageByParent[] r0 = (androidx.compose.ui.node.LayoutNode.UsageByParent[]) r0
                return r0
        }
    }

    /* compiled from: LayoutNode.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.ui.node.LayoutNode$LayoutState[] r0 = androidx.compose.ui.node.LayoutNode.LayoutState.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.ui.node.LayoutNode$LayoutState r1 = androidx.compose.ui.node.LayoutNode.LayoutState.Idle     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.ui.node.LayoutNode.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    public static /* synthetic */ int $r8$lambda$v5Gl54jK8xf16ZMpBrSYVHu9XVY(androidx.compose.ui.node.LayoutNode r0, androidx.compose.ui.node.LayoutNode r1) {
            int r0 = ZComparator$lambda$41(r0, r1)
            return r0
    }

    static {
            androidx.compose.ui.node.LayoutNode$Companion r0 = new androidx.compose.ui.node.LayoutNode$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.node.LayoutNode.Companion = r0
            r0 = 8
            androidx.compose.ui.node.LayoutNode.$stable = r0
            androidx.compose.ui.node.LayoutNode$Companion$ErrorMeasurePolicy$1 r0 = new androidx.compose.ui.node.LayoutNode$Companion$ErrorMeasurePolicy$1
            r0.<init>()
            androidx.compose.ui.node.LayoutNode$NoIntrinsicsMeasurePolicy r0 = (androidx.compose.ui.node.LayoutNode.NoIntrinsicsMeasurePolicy) r0
            androidx.compose.ui.node.LayoutNode.ErrorMeasurePolicy = r0
            androidx.compose.ui.node.LayoutNode$Companion$Constructor$1 r0 = androidx.compose.ui.node.LayoutNode$Companion$Constructor$1.INSTANCE
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.ui.node.LayoutNode.Constructor = r0
            androidx.compose.ui.node.LayoutNode$Companion$DummyViewConfiguration$1 r0 = new androidx.compose.ui.node.LayoutNode$Companion$DummyViewConfiguration$1
            r0.<init>()
            androidx.compose.ui.platform.ViewConfiguration r0 = (androidx.compose.ui.platform.ViewConfiguration) r0
            androidx.compose.ui.node.LayoutNode.DummyViewConfiguration = r0
            androidx.compose.ui.node.LayoutNode$$ExternalSyntheticLambda0 r0 = new androidx.compose.ui.node.LayoutNode$$ExternalSyntheticLambda0
            r0.<init>()
            androidx.compose.ui.node.LayoutNode.ZComparator = r0
            return
    }

    public LayoutNode() {
            r3 = this;
            r0 = 3
            r1 = 0
            r2 = 0
            r3.<init>(r2, r2, r0, r1)
            return
    }

    public LayoutNode(boolean r4, int r5) {
            r3 = this;
            r3.<init>()
            r3.isVirtual = r4
            r3.semanticsId = r5
            androidx.compose.ui.node.MutableVectorWithMutationTracking r4 = new androidx.compose.ui.node.MutableVectorWithMutationTracking
            androidx.compose.runtime.collection.MutableVector r5 = new androidx.compose.runtime.collection.MutableVector
            r0 = 16
            androidx.compose.ui.node.LayoutNode[] r1 = new androidx.compose.ui.node.LayoutNode[r0]
            r2 = 0
            r5.<init>(r1, r2)
            androidx.compose.ui.node.LayoutNode$_foldedChildren$1 r1 = new androidx.compose.ui.node.LayoutNode$_foldedChildren$1
            r1.<init>(r3)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r4.<init>(r5, r1)
            r3._foldedChildren = r4
            androidx.compose.runtime.collection.MutableVector r4 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.node.LayoutNode[] r5 = new androidx.compose.ui.node.LayoutNode[r0]
            r4.<init>(r5, r2)
            r3._zSortedChildren = r4
            r4 = 1
            r3.zSortedChildrenInvalidated = r4
            androidx.compose.ui.node.LayoutNode$NoIntrinsicsMeasurePolicy r5 = androidx.compose.ui.node.LayoutNode.ErrorMeasurePolicy
            androidx.compose.ui.layout.MeasurePolicy r5 = (androidx.compose.ui.layout.MeasurePolicy) r5
            r3.measurePolicy = r5
            androidx.compose.ui.unit.Density r5 = androidx.compose.ui.node.LayoutNodeKt.access$getDefaultDensity$p()
            r3.density = r5
            androidx.compose.ui.unit.LayoutDirection r5 = androidx.compose.ui.unit.LayoutDirection.Ltr
            r3.layoutDirection = r5
            androidx.compose.ui.platform.ViewConfiguration r5 = androidx.compose.ui.node.LayoutNode.DummyViewConfiguration
            r3.viewConfiguration = r5
            androidx.compose.runtime.CompositionLocalMap$Companion r5 = androidx.compose.runtime.CompositionLocalMap.Companion
            androidx.compose.runtime.CompositionLocalMap r5 = r5.getEmpty()
            r3.compositionLocalMap = r5
            androidx.compose.ui.node.LayoutNode$UsageByParent r5 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
            r3.intrinsicsUsageByParent = r5
            androidx.compose.ui.node.LayoutNode$UsageByParent r5 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
            r3.previousIntrinsicsUsageByParent = r5
            androidx.compose.ui.node.NodeChain r5 = new androidx.compose.ui.node.NodeChain
            r5.<init>(r3)
            r3.nodes = r5
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r5 = new androidx.compose.ui.node.LayoutNodeLayoutDelegate
            r5.<init>(r3)
            r3.layoutDelegate = r5
            r3.innerLayerCoordinatorIsDirty = r4
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            r3._modifier = r4
            return
    }

    public /* synthetic */ LayoutNode(boolean r1, int r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r4 = r3 & 1
            if (r4 == 0) goto L5
            r1 = 0
        L5:
            r3 = r3 & 2
            if (r3 == 0) goto Ld
            int r2 = androidx.compose.ui.semantics.SemanticsModifierKt.generateSemanticsId()
        Ld:
            r0.<init>(r1, r2)
            return
    }

    private static final int ZComparator$lambda$41(androidx.compose.ui.node.LayoutNode r2, androidx.compose.ui.node.LayoutNode r3) {
            float r0 = r2.getZIndex()
            float r1 = r3.getZIndex()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L19
            int r2 = r2.getPlaceOrder$ui_release()
            int r3 = r3.getPlaceOrder$ui_release()
            int r2 = kotlin.jvm.internal.Intrinsics.compare(r2, r3)
            goto L25
        L19:
            float r2 = r2.getZIndex()
            float r3 = r3.getZIndex()
            int r2 = java.lang.Float.compare(r2, r3)
        L25:
            return r2
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function0 access$getConstructor$cp() {
            kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode> r0 = androidx.compose.ui.node.LayoutNode.Constructor
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.platform.ViewConfiguration access$getDummyViewConfiguration$cp() {
            androidx.compose.ui.platform.ViewConfiguration r0 = androidx.compose.ui.node.LayoutNode.DummyViewConfiguration
            return r0
    }

    public static final /* synthetic */ java.util.Comparator access$getZComparator$cp() {
            java.util.Comparator<androidx.compose.ui.node.LayoutNode> r0 = androidx.compose.ui.node.LayoutNode.ZComparator
            return r0
    }

    public static final /* synthetic */ void access$setIgnoreRemeasureRequests$p(androidx.compose.ui.node.LayoutNode r0, boolean r1) {
            r0.ignoreRemeasureRequests = r1
            return
    }

    private final void applyModifier(androidx.compose.ui.Modifier r2) {
            r1 = this;
            r1._modifier = r2
            androidx.compose.ui.node.NodeChain r0 = r1.nodes
            r0.updateFrom$ui_release(r2)
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r2 = r1.layoutDelegate
            r2.updateParentData()
            androidx.compose.ui.node.LayoutNode r2 = r1.lookaheadRoot
            if (r2 != 0) goto L21
            androidx.compose.ui.node.NodeChain r2 = r1.nodes
            r0 = 512(0x200, float:7.17E-43)
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            boolean r2 = r2.m5371hasH91voCI$ui_release(r0)
            if (r2 == 0) goto L21
            r1.setLookaheadRoot(r1)
        L21:
            return
    }

    private final void clearSubtreePlacementIntrinsicsUsage() {
            r6 = this;
            androidx.compose.ui.node.LayoutNode$UsageByParent r0 = r6.intrinsicsUsageByParent
            r6.previousIntrinsicsUsageByParent = r0
            androidx.compose.ui.node.LayoutNode$UsageByParent r0 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
            r6.intrinsicsUsageByParent = r0
            androidx.compose.runtime.collection.MutableVector r0 = r6.get_children$ui_release()
            int r1 = r0.getSize()
            if (r1 <= 0) goto L28
            java.lang.Object[] r0 = r0.getContent()
            r2 = 0
        L17:
            r3 = r0[r2]
            androidx.compose.ui.node.LayoutNode r3 = (androidx.compose.ui.node.LayoutNode) r3
            androidx.compose.ui.node.LayoutNode$UsageByParent r4 = r3.intrinsicsUsageByParent
            androidx.compose.ui.node.LayoutNode$UsageByParent r5 = androidx.compose.ui.node.LayoutNode.UsageByParent.InLayoutBlock
            if (r4 != r5) goto L24
            r3.clearSubtreePlacementIntrinsicsUsage()
        L24:
            int r2 = r2 + 1
            if (r2 < r1) goto L17
        L28:
            return
    }

    private final java.lang.String debugTreeToString(int r8) {
            r7 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
            r2 = r1
        L7:
            if (r2 >= r8) goto L11
            java.lang.String r3 = "  "
            r0.append(r3)
            int r2 = r2 + 1
            goto L7
        L11:
            java.lang.String r2 = "|-"
            r0.append(r2)
            java.lang.String r2 = r7.toString()
            r0.append(r2)
            r2 = 10
            r0.append(r2)
            androidx.compose.runtime.collection.MutableVector r2 = r7.get_children$ui_release()
            int r3 = r2.getSize()
            if (r3 <= 0) goto L43
            java.lang.Object[] r2 = r2.getContent()
            r4 = r1
        L32:
            r5 = r2[r4]
            androidx.compose.ui.node.LayoutNode r5 = (androidx.compose.ui.node.LayoutNode) r5
            int r6 = r8 + 1
            java.lang.String r5 = r5.debugTreeToString(r6)
            r0.append(r5)
            int r4 = r4 + 1
            if (r4 < r3) goto L32
        L43:
            java.lang.String r0 = r0.toString()
            if (r8 != 0) goto L59
            int r8 = r0.length()
            int r8 = r8 + (-1)
            java.lang.String r0 = r0.substring(r1, r8)
            java.lang.String r8 = "this as java.lang.String…ing(startIndex, endIndex)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r8)
        L59:
            return r0
    }

    static /* synthetic */ java.lang.String debugTreeToString$default(androidx.compose.ui.node.LayoutNode r0, int r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            java.lang.String r0 = r0.debugTreeToString(r1)
            return r0
    }

    @kotlin.Deprecated(message = "Temporary API to support ConstraintLayout prototyping.")
    public static /* synthetic */ void getCanMultiMeasure$ui_release$annotations() {
            return
    }

    public static /* synthetic */ void getCompositeKeyHash$annotations() {
            return
    }

    private final androidx.compose.ui.node.NodeCoordinator getInnerLayerCoordinator() {
            r4 = this;
            boolean r0 = r4.innerLayerCoordinatorIsDirty
            if (r0 == 0) goto L2f
            androidx.compose.ui.node.NodeCoordinator r0 = r4.getInnerCoordinator$ui_release()
            androidx.compose.ui.node.NodeCoordinator r1 = r4.getOuterCoordinator$ui_release()
            androidx.compose.ui.node.NodeCoordinator r1 = r1.getWrappedBy$ui_release()
            r2 = 0
            r4._innerLayerCoordinator = r2
        L13:
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r3 != 0) goto L2f
            if (r0 == 0) goto L20
            androidx.compose.ui.node.OwnedLayer r3 = r0.getLayer()
            goto L21
        L20:
            r3 = r2
        L21:
            if (r3 == 0) goto L26
            r4._innerLayerCoordinator = r0
            goto L2f
        L26:
            if (r0 == 0) goto L2d
            androidx.compose.ui.node.NodeCoordinator r0 = r0.getWrappedBy$ui_release()
            goto L13
        L2d:
            r0 = r2
            goto L13
        L2f:
            androidx.compose.ui.node.NodeCoordinator r0 = r4._innerLayerCoordinator
            if (r0 == 0) goto L45
            androidx.compose.ui.node.OwnedLayer r1 = r0.getLayer()
            if (r1 == 0) goto L3a
            goto L45
        L3a:
            java.lang.String r0 = "layer was not set"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateExceptionForNullCheck(r0)
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
        L45:
            return r0
    }

    private final androidx.compose.ui.node.IntrinsicsPolicy getOrCreateIntrinsicsPolicy() {
            r2 = this;
            androidx.compose.ui.node.IntrinsicsPolicy r0 = r2.intrinsicsPolicy
            if (r0 != 0) goto Lf
            androidx.compose.ui.node.IntrinsicsPolicy r0 = new androidx.compose.ui.node.IntrinsicsPolicy
            androidx.compose.ui.layout.MeasurePolicy r1 = r2.getMeasurePolicy()
            r0.<init>(r2, r1)
            r2.intrinsicsPolicy = r0
        Lf:
            return r0
    }

    private final float getZIndex() {
            r1 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r0 = r1.getMeasurePassDelegate$ui_release()
            float r0 = r0.getZIndex$ui_release()
            return r0
    }

    public static /* synthetic */ void getZSortedChildren$annotations() {
            return
    }

    /* renamed from: hitTest-M_7yMNQ$ui_release$default  reason: not valid java name */
    public static /* synthetic */ void m5323hitTestM_7yMNQ$ui_release$default(androidx.compose.ui.node.LayoutNode r6, long r7, androidx.compose.ui.node.HitTestResult r9, boolean r10, boolean r11, int r12, java.lang.Object r13) {
            r13 = r12 & 4
            if (r13 == 0) goto L5
            r10 = 0
        L5:
            r4 = r10
            r10 = r12 & 8
            if (r10 == 0) goto Lb
            r11 = 1
        Lb:
            r5 = r11
            r0 = r6
            r1 = r7
            r3 = r9
            r0.m5327hitTestM_7yMNQ$ui_release(r1, r3, r4, r5)
            return
    }

    /* renamed from: hitTestSemantics-M_7yMNQ$ui_release$default  reason: not valid java name */
    public static /* synthetic */ void m5324hitTestSemanticsM_7yMNQ$ui_release$default(androidx.compose.ui.node.LayoutNode r7, long r8, androidx.compose.ui.node.HitTestResult r10, boolean r11, boolean r12, int r13, java.lang.Object r14) {
            r14 = r13 & 4
            r0 = 1
            if (r14 == 0) goto L7
            r5 = r0
            goto L8
        L7:
            r5 = r11
        L8:
            r11 = r13 & 8
            if (r11 == 0) goto Le
            r6 = r0
            goto Lf
        Le:
            r6 = r12
        Lf:
            r1 = r7
            r2 = r8
            r4 = r10
            r1.m5328hitTestSemanticsM_7yMNQ$ui_release(r2, r4, r5, r6)
            return
    }

    private final void invalidateFocusOnAttach() {
            r9 = this;
            androidx.compose.ui.node.NodeChain r0 = r9.nodes
            r1 = 1024(0x400, float:1.435E-42)
            int r2 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            r3 = 2048(0x800, float:2.87E-42)
            int r4 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r3)
            r2 = r2 | r4
            r4 = 4096(0x1000, float:5.74E-42)
            int r5 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r4)
            r2 = r2 | r5
            boolean r0 = r0.has$ui_release(r2)
            if (r0 == 0) goto L5b
            androidx.compose.ui.node.NodeChain r0 = r9.nodes
            androidx.compose.ui.Modifier$Node r0 = r0.getHead$ui_release()
        L22:
            if (r0 == 0) goto L5b
            int r2 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            int r5 = r0.getKindSet$ui_release()
            r2 = r2 & r5
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L33
            r2 = r5
            goto L34
        L33:
            r2 = r6
        L34:
            int r7 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r3)
            int r8 = r0.getKindSet$ui_release()
            r7 = r7 & r8
            if (r7 == 0) goto L41
            r7 = r5
            goto L42
        L41:
            r7 = r6
        L42:
            r2 = r2 | r7
            int r7 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r4)
            int r8 = r0.getKindSet$ui_release()
            r7 = r7 & r8
            if (r7 == 0) goto L4f
            goto L50
        L4f:
            r5 = r6
        L50:
            r2 = r2 | r5
            if (r2 == 0) goto L56
            androidx.compose.ui.node.NodeKindKt.autoInvalidateInsertedNode(r0)
        L56:
            androidx.compose.ui.Modifier$Node r0 = r0.getChild$ui_release()
            goto L22
        L5b:
            return
    }

    public static /* synthetic */ void invalidateSubtree$default(androidx.compose.ui.node.LayoutNode r0, boolean r1, int r2, java.lang.Object r3) {
            r3 = 1
            r2 = r2 & r3
            if (r2 == 0) goto L5
            r1 = r3
        L5:
            r0.invalidateSubtree(r1)
            return
    }

    private final void invalidateUnfoldedVirtualChildren() {
            r1 = this;
            int r0 = r1.virtualChildrenCount
            if (r0 <= 0) goto L7
            r0 = 1
            r1.unfoldedVirtualChildrenListDirty = r0
        L7:
            boolean r0 = r1.isVirtual
            if (r0 == 0) goto L12
            androidx.compose.ui.node.LayoutNode r0 = r1._foldedParent
            if (r0 == 0) goto L12
            r0.invalidateUnfoldedVirtualChildren()
        L12:
            return
    }

    /* renamed from: lookaheadRemeasure-_Sx5XlM$ui_release$default  reason: not valid java name */
    public static /* synthetic */ boolean m5325lookaheadRemeasure_Sx5XlM$ui_release$default(androidx.compose.ui.node.LayoutNode r0, androidx.compose.ui.unit.Constraints r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto La
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r0.layoutDelegate
            androidx.compose.ui.unit.Constraints r1 = r1.m5344getLastLookaheadConstraintsDWUhwKw()
        La:
            boolean r0 = r0.m5329lookaheadRemeasure_Sx5XlM$ui_release(r1)
            return r0
    }

    private final void onChildRemoved(androidx.compose.ui.node.LayoutNode r5) {
            r4 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r5.layoutDelegate
            int r0 = r0.getChildrenAccessingCoordinatesDuringPlacement()
            if (r0 <= 0) goto L13
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r4.layoutDelegate
            int r1 = r0.getChildrenAccessingCoordinatesDuringPlacement()
            int r1 = r1 + (-1)
            r0.setChildrenAccessingCoordinatesDuringPlacement(r1)
        L13:
            androidx.compose.ui.node.Owner r0 = r4.owner
            if (r0 == 0) goto L1a
            r5.detach$ui_release()
        L1a:
            r0 = 0
            r5._foldedParent = r0
            androidx.compose.ui.node.NodeCoordinator r1 = r5.getOuterCoordinator$ui_release()
            r1.setWrappedBy$ui_release(r0)
            boolean r1 = r5.isVirtual
            if (r1 == 0) goto L4e
            int r1 = r4.virtualChildrenCount
            int r1 = r1 + (-1)
            r4.virtualChildrenCount = r1
            androidx.compose.ui.node.MutableVectorWithMutationTracking<androidx.compose.ui.node.LayoutNode> r5 = r5._foldedChildren
            androidx.compose.runtime.collection.MutableVector r5 = r5.getVector()
            int r1 = r5.getSize()
            if (r1 <= 0) goto L4e
            java.lang.Object[] r5 = r5.getContent()
            r2 = 0
        L3f:
            r3 = r5[r2]
            androidx.compose.ui.node.LayoutNode r3 = (androidx.compose.ui.node.LayoutNode) r3
            androidx.compose.ui.node.NodeCoordinator r3 = r3.getOuterCoordinator$ui_release()
            r3.setWrappedBy$ui_release(r0)
            int r2 = r2 + 1
            if (r2 < r1) goto L3f
        L4e:
            r4.invalidateUnfoldedVirtualChildren()
            r4.onZSortedChildrenInvalidated$ui_release()
            return
    }

    private final void onDensityOrLayoutDirectionChanged() {
            r1 = this;
            r1.invalidateMeasurements$ui_release()
            androidx.compose.ui.node.LayoutNode r0 = r1.getParent$ui_release()
            if (r0 == 0) goto Lc
            r0.invalidateLayer$ui_release()
        Lc:
            r1.invalidateLayers$ui_release()
            return
    }

    private final void recreateUnfoldedChildrenIfDirty() {
            r6 = this;
            boolean r0 = r6.unfoldedVirtualChildrenListDirty
            if (r0 == 0) goto L49
            r0 = 0
            r6.unfoldedVirtualChildrenListDirty = r0
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.LayoutNode> r1 = r6._unfoldedChildren
            if (r1 != 0) goto L16
            androidx.compose.runtime.collection.MutableVector r1 = new androidx.compose.runtime.collection.MutableVector
            r2 = 16
            androidx.compose.ui.node.LayoutNode[] r2 = new androidx.compose.ui.node.LayoutNode[r2]
            r1.<init>(r2, r0)
            r6._unfoldedChildren = r1
        L16:
            r1.clear()
            androidx.compose.ui.node.MutableVectorWithMutationTracking<androidx.compose.ui.node.LayoutNode> r2 = r6._foldedChildren
            androidx.compose.runtime.collection.MutableVector r2 = r2.getVector()
            int r3 = r2.getSize()
            if (r3 <= 0) goto L44
            java.lang.Object[] r2 = r2.getContent()
        L29:
            r4 = r2[r0]
            androidx.compose.ui.node.LayoutNode r4 = (androidx.compose.ui.node.LayoutNode) r4
            boolean r5 = r4.isVirtual
            if (r5 == 0) goto L3d
            androidx.compose.runtime.collection.MutableVector r4 = r4.get_children$ui_release()
            int r5 = r1.getSize()
            r1.addAll(r5, r4)
            goto L40
        L3d:
            r1.add(r4)
        L40:
            int r0 = r0 + 1
            if (r0 < r3) goto L29
        L44:
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r6.layoutDelegate
            r0.markChildrenDirty()
        L49:
            return
    }

    /* renamed from: remeasure-_Sx5XlM$ui_release$default  reason: not valid java name */
    public static /* synthetic */ boolean m5326remeasure_Sx5XlM$ui_release$default(androidx.compose.ui.node.LayoutNode r0, androidx.compose.ui.unit.Constraints r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto La
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r0.layoutDelegate
            androidx.compose.ui.unit.Constraints r1 = r1.m5343getLastConstraintsDWUhwKw()
        La:
            boolean r0 = r0.m5330remeasure_Sx5XlM$ui_release(r1)
            return r0
    }

    public static /* synthetic */ void requestLookaheadRelayout$ui_release$default(androidx.compose.ui.node.LayoutNode r0, boolean r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r0.requestLookaheadRelayout$ui_release(r1)
            return
    }

    public static /* synthetic */ void requestLookaheadRemeasure$ui_release$default(androidx.compose.ui.node.LayoutNode r1, boolean r2, boolean r3, boolean r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L5
            r2 = 0
        L5:
            r6 = r5 & 2
            r0 = 1
            if (r6 == 0) goto Lb
            r3 = r0
        Lb:
            r5 = r5 & 4
            if (r5 == 0) goto L10
            r4 = r0
        L10:
            r1.requestLookaheadRemeasure$ui_release(r2, r3, r4)
            return
    }

    public static /* synthetic */ void requestRelayout$ui_release$default(androidx.compose.ui.node.LayoutNode r0, boolean r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r0.requestRelayout$ui_release(r1)
            return
    }

    public static /* synthetic */ void requestRemeasure$ui_release$default(androidx.compose.ui.node.LayoutNode r1, boolean r2, boolean r3, boolean r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L5
            r2 = 0
        L5:
            r6 = r5 & 2
            r0 = 1
            if (r6 == 0) goto Lb
            r3 = r0
        Lb:
            r5 = r5 & 4
            if (r5 == 0) goto L10
            r4 = r0
        L10:
            r1.requestRemeasure$ui_release(r2, r3, r4)
            return
    }

    private final void resetModifierState() {
            r1 = this;
            androidx.compose.ui.node.NodeChain r0 = r1.nodes
            r0.resetState$ui_release()
            return
    }

    private final void setLookaheadRoot(androidx.compose.ui.node.LayoutNode r3) {
            r2 = this;
            androidx.compose.ui.node.LayoutNode r0 = r2.lookaheadRoot
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto L30
            r2.lookaheadRoot = r3
            if (r3 == 0) goto L2d
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r3 = r2.layoutDelegate
            r3.ensureLookaheadDelegateCreated$ui_release()
            androidx.compose.ui.node.NodeCoordinator r3 = r2.getOuterCoordinator$ui_release()
            androidx.compose.ui.node.NodeCoordinator r0 = r2.getInnerCoordinator$ui_release()
            androidx.compose.ui.node.NodeCoordinator r0 = r0.getWrapped$ui_release()
        L1d:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r1 != 0) goto L2d
            if (r3 == 0) goto L2d
            r3.ensureLookaheadDelegateCreated()
            androidx.compose.ui.node.NodeCoordinator r3 = r3.getWrapped$ui_release()
            goto L1d
        L2d:
            r2.invalidateMeasurements$ui_release()
        L30:
            return
    }

    private final boolean shouldInvalidateParentLayer() {
            r6 = this;
            androidx.compose.ui.node.NodeChain r0 = r6.nodes
            r1 = 4
            int r2 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            boolean r0 = r0.m5371hasH91voCI$ui_release(r2)
            r2 = 1
            r3 = 2
            if (r0 == 0) goto L1c
            androidx.compose.ui.node.NodeChain r0 = r6.nodes
            int r4 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r3)
            boolean r0 = r0.m5371hasH91voCI$ui_release(r4)
            if (r0 != 0) goto L1c
            return r2
        L1c:
            androidx.compose.ui.node.NodeChain r0 = r6.nodes
            androidx.compose.ui.Modifier$Node r0 = r0.getHead$ui_release()
        L22:
            if (r0 == 0) goto L53
            int r4 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r3)
            int r5 = r0.getKindSet$ui_release()
            r4 = r4 & r5
            if (r4 == 0) goto L42
            r4 = r0
            androidx.compose.ui.node.DelegatableNode r4 = (androidx.compose.ui.node.DelegatableNode) r4
            int r5 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r3)
            androidx.compose.ui.node.NodeCoordinator r4 = androidx.compose.ui.node.DelegatableNodeKt.m5297requireCoordinator64DMado(r4, r5)
            androidx.compose.ui.node.OwnedLayer r4 = r4.getLayer()
            if (r4 == 0) goto L42
            r0 = 0
            return r0
        L42:
            int r4 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            int r5 = r0.getKindSet$ui_release()
            r4 = r4 & r5
            if (r4 == 0) goto L4e
            return r2
        L4e:
            androidx.compose.ui.Modifier$Node r0 = r0.getChild$ui_release()
            goto L22
        L53:
            return r2
    }

    public final void attach$ui_release(androidx.compose.ui.node.Owner r7) {
            r6 = this;
            androidx.compose.ui.node.Owner r0 = r6.owner
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L8
            r0 = r2
            goto L9
        L8:
            r0 = r1
        L9:
            r3 = 0
            if (r0 != 0) goto L2c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "Cannot attach "
            r0.<init>(r4)
            java.lang.StringBuilder r0 = r0.append(r6)
            java.lang.String r4 = " as it already is attached.  Tree: "
            java.lang.StringBuilder r0 = r0.append(r4)
            java.lang.String r4 = debugTreeToString$default(r6, r1, r2, r3)
            java.lang.StringBuilder r0 = r0.append(r4)
            java.lang.String r0 = r0.toString()
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        L2c:
            androidx.compose.ui.node.LayoutNode r0 = r6._foldedParent
            if (r0 == 0) goto L3f
            if (r0 == 0) goto L35
            androidx.compose.ui.node.Owner r0 = r0.owner
            goto L36
        L35:
            r0 = r3
        L36:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 == 0) goto L3d
            goto L3f
        L3d:
            r0 = r1
            goto L40
        L3f:
            r0 = r2
        L40:
            if (r0 != 0) goto L8a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "Attaching to a different owner("
            r0.<init>(r4)
            java.lang.StringBuilder r0 = r0.append(r7)
            java.lang.String r4 = ") than the parent's owner("
            java.lang.StringBuilder r0 = r0.append(r4)
            androidx.compose.ui.node.LayoutNode r4 = r6.getParent$ui_release()
            if (r4 == 0) goto L5c
            androidx.compose.ui.node.Owner r4 = r4.owner
            goto L5d
        L5c:
            r4 = r3
        L5d:
            java.lang.StringBuilder r0 = r0.append(r4)
            java.lang.String r4 = "). This tree: "
            java.lang.StringBuilder r0 = r0.append(r4)
            java.lang.String r4 = debugTreeToString$default(r6, r1, r2, r3)
            java.lang.StringBuilder r0 = r0.append(r4)
            java.lang.String r4 = " Parent tree: "
            java.lang.StringBuilder r0 = r0.append(r4)
            androidx.compose.ui.node.LayoutNode r4 = r6._foldedParent
            if (r4 == 0) goto L7e
            java.lang.String r4 = debugTreeToString$default(r4, r1, r2, r3)
            goto L7f
        L7e:
            r4 = r3
        L7f:
            java.lang.StringBuilder r0 = r0.append(r4)
            java.lang.String r0 = r0.toString()
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        L8a:
            androidx.compose.ui.node.LayoutNode r0 = r6.getParent$ui_release()
            if (r0 != 0) goto La0
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r4 = r6.getMeasurePassDelegate$ui_release()
            r4.setPlaced$ui_release(r2)
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r4 = r6.getLookaheadPassDelegate$ui_release()
            if (r4 == 0) goto La0
            r4.setPlaced(r2)
        La0:
            androidx.compose.ui.node.NodeCoordinator r4 = r6.getOuterCoordinator$ui_release()
            if (r0 == 0) goto Lab
            androidx.compose.ui.node.NodeCoordinator r5 = r0.getInnerCoordinator$ui_release()
            goto Lac
        Lab:
            r5 = r3
        Lac:
            r4.setWrappedBy$ui_release(r5)
            r6.owner = r7
            if (r0 == 0) goto Lb6
            int r4 = r0.depth
            goto Lb7
        Lb6:
            r4 = -1
        Lb7:
            int r4 = r4 + r2
            r6.depth = r4
            androidx.compose.ui.Modifier r4 = r6.pendingModifier
            if (r4 == 0) goto Lc1
            r6.applyModifier(r4)
        Lc1:
            r6.pendingModifier = r3
            androidx.compose.ui.node.NodeChain r3 = r6.nodes
            r4 = 8
            int r4 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r4)
            boolean r3 = r3.m5371hasH91voCI$ui_release(r4)
            if (r3 == 0) goto Ld4
            r6.invalidateSemantics$ui_release()
        Ld4:
            r7.onAttach(r6)
            boolean r3 = r6.isVirtualLookaheadRoot
            if (r3 == 0) goto Ldf
            r6.setLookaheadRoot(r6)
            goto L101
        Ldf:
            androidx.compose.ui.node.LayoutNode r3 = r6._foldedParent
            if (r3 == 0) goto Le7
            androidx.compose.ui.node.LayoutNode r3 = r3.lookaheadRoot
            if (r3 != 0) goto Le9
        Le7:
            androidx.compose.ui.node.LayoutNode r3 = r6.lookaheadRoot
        Le9:
            r6.setLookaheadRoot(r3)
            androidx.compose.ui.node.LayoutNode r3 = r6.lookaheadRoot
            if (r3 != 0) goto L101
            androidx.compose.ui.node.NodeChain r3 = r6.nodes
            r4 = 512(0x200, float:7.17E-43)
            int r4 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r4)
            boolean r3 = r3.m5371hasH91voCI$ui_release(r4)
            if (r3 == 0) goto L101
            r6.setLookaheadRoot(r6)
        L101:
            boolean r3 = r6.isDeactivated()
            if (r3 != 0) goto L10c
            androidx.compose.ui.node.NodeChain r3 = r6.nodes
            r3.markAsAttached()
        L10c:
            androidx.compose.ui.node.MutableVectorWithMutationTracking<androidx.compose.ui.node.LayoutNode> r3 = r6._foldedChildren
            androidx.compose.runtime.collection.MutableVector r3 = r3.getVector()
            int r4 = r3.getSize()
            if (r4 <= 0) goto L126
            java.lang.Object[] r3 = r3.getContent()
        L11c:
            r5 = r3[r1]
            androidx.compose.ui.node.LayoutNode r5 = (androidx.compose.ui.node.LayoutNode) r5
            r5.attach$ui_release(r7)
            int r1 = r1 + r2
            if (r1 < r4) goto L11c
        L126:
            boolean r1 = r6.isDeactivated()
            if (r1 != 0) goto L131
            androidx.compose.ui.node.NodeChain r1 = r6.nodes
            r1.runAttachLifecycle()
        L131:
            r6.invalidateMeasurements$ui_release()
            if (r0 == 0) goto L139
            r0.invalidateMeasurements$ui_release()
        L139:
            androidx.compose.ui.node.NodeCoordinator r0 = r6.getOuterCoordinator$ui_release()
            androidx.compose.ui.node.NodeCoordinator r1 = r6.getInnerCoordinator$ui_release()
            androidx.compose.ui.node.NodeCoordinator r1 = r1.getWrapped$ui_release()
        L145:
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r2 != 0) goto L155
            if (r0 == 0) goto L155
            r0.onLayoutNodeAttach()
            androidx.compose.ui.node.NodeCoordinator r0 = r0.getWrapped$ui_release()
            goto L145
        L155:
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.node.Owner, kotlin.Unit> r0 = r6.onAttach
            if (r0 == 0) goto L15c
            r0.invoke(r7)
        L15c:
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r7 = r6.layoutDelegate
            r7.updateParentData()
            boolean r7 = r6.isDeactivated()
            if (r7 != 0) goto L16a
            r6.invalidateFocusOnAttach()
        L16a:
            return
    }

    public final void clearSubtreeIntrinsicsUsage$ui_release() {
            r6 = this;
            androidx.compose.ui.node.LayoutNode$UsageByParent r0 = r6.intrinsicsUsageByParent
            r6.previousIntrinsicsUsageByParent = r0
            androidx.compose.ui.node.LayoutNode$UsageByParent r0 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
            r6.intrinsicsUsageByParent = r0
            androidx.compose.runtime.collection.MutableVector r0 = r6.get_children$ui_release()
            int r1 = r0.getSize()
            if (r1 <= 0) goto L28
            java.lang.Object[] r0 = r0.getContent()
            r2 = 0
        L17:
            r3 = r0[r2]
            androidx.compose.ui.node.LayoutNode r3 = (androidx.compose.ui.node.LayoutNode) r3
            androidx.compose.ui.node.LayoutNode$UsageByParent r4 = r3.intrinsicsUsageByParent
            androidx.compose.ui.node.LayoutNode$UsageByParent r5 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
            if (r4 == r5) goto L24
            r3.clearSubtreeIntrinsicsUsage$ui_release()
        L24:
            int r2 = r2 + 1
            if (r2 < r1) goto L17
        L28:
            return
    }

    public final void detach$ui_release() {
            r8 = this;
            androidx.compose.ui.node.Owner r0 = r8.owner
            r1 = 1
            r2 = 0
            r3 = 0
            if (r0 != 0) goto L29
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "Cannot detach node that is already detached!  Tree: "
            r0.<init>(r4)
            androidx.compose.ui.node.LayoutNode r4 = r8.getParent$ui_release()
            if (r4 == 0) goto L18
            java.lang.String r3 = debugTreeToString$default(r4, r2, r1, r3)
        L18:
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r0 = r0.toString()
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateExceptionForNullCheck(r0)
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
        L29:
            androidx.compose.ui.node.LayoutNode r4 = r8.getParent$ui_release()
            if (r4 == 0) goto L49
            r4.invalidateLayer$ui_release()
            r4.invalidateMeasurements$ui_release()
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r4 = r8.getMeasurePassDelegate$ui_release()
            androidx.compose.ui.node.LayoutNode$UsageByParent r5 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
            r4.setMeasuredByParent$ui_release(r5)
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r4 = r8.getLookaheadPassDelegate$ui_release()
            if (r4 == 0) goto L49
            androidx.compose.ui.node.LayoutNode$UsageByParent r5 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
            r4.setMeasuredByParent$ui_release(r5)
        L49:
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r4 = r8.layoutDelegate
            r4.resetAlignmentLines()
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.node.Owner, kotlin.Unit> r4 = r8.onDetach
            if (r4 == 0) goto L55
            r4.invoke(r0)
        L55:
            androidx.compose.ui.node.NodeChain r4 = r8.nodes
            r5 = 8
            int r5 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r5)
            boolean r4 = r4.m5371hasH91voCI$ui_release(r5)
            if (r4 == 0) goto L66
            r8.invalidateSemantics$ui_release()
        L66:
            androidx.compose.ui.node.NodeChain r4 = r8.nodes
            r4.runDetachLifecycle$ui_release()
            access$setIgnoreRemeasureRequests$p(r8, r1)
            androidx.compose.ui.node.MutableVectorWithMutationTracking<androidx.compose.ui.node.LayoutNode> r4 = r8._foldedChildren
            androidx.compose.runtime.collection.MutableVector r4 = r4.getVector()
            int r5 = r4.getSize()
            if (r5 <= 0) goto L89
            java.lang.Object[] r4 = r4.getContent()
            r6 = r2
        L7f:
            r7 = r4[r6]
            androidx.compose.ui.node.LayoutNode r7 = (androidx.compose.ui.node.LayoutNode) r7
            r7.detach$ui_release()
            int r6 = r6 + r1
            if (r6 < r5) goto L7f
        L89:
            access$setIgnoreRemeasureRequests$p(r8, r2)
            androidx.compose.ui.node.NodeChain r1 = r8.nodes
            r1.markAsDetached$ui_release()
            r0.onDetach(r8)
            r8.owner = r3
            r8.setLookaheadRoot(r3)
            r8.depth = r2
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r0 = r8.getMeasurePassDelegate$ui_release()
            r0.onNodeDetached()
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r0 = r8.getLookaheadPassDelegate$ui_release()
            if (r0 == 0) goto Lab
            r0.onNodeDetached()
        Lab:
            return
    }

    public final void dispatchOnPositionedCallbacks$ui_release() {
            r11 = this;
            androidx.compose.ui.node.LayoutNode$LayoutState r0 = r11.getLayoutState$ui_release()
            androidx.compose.ui.node.LayoutNode$LayoutState r1 = androidx.compose.ui.node.LayoutNode.LayoutState.Idle
            if (r0 != r1) goto Lb0
            boolean r0 = r11.getLayoutPending$ui_release()
            if (r0 != 0) goto Lb0
            boolean r0 = r11.getMeasurePending$ui_release()
            if (r0 != 0) goto Lb0
            boolean r0 = r11.isDeactivated()
            if (r0 == 0) goto L1c
            goto Lb0
        L1c:
            boolean r0 = r11.isPlaced()
            if (r0 != 0) goto L23
            return
        L23:
            androidx.compose.ui.node.NodeChain r0 = r11.nodes
            r1 = 256(0x100, float:3.59E-43)
            int r2 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            int r3 = androidx.compose.ui.node.NodeChain.access$getAggregateChildKindSet(r0)
            r3 = r3 & r2
            if (r3 == 0) goto Lb0
            androidx.compose.ui.Modifier$Node r0 = r0.getHead$ui_release()
        L36:
            if (r0 == 0) goto Lb0
            int r3 = r0.getKindSet$ui_release()
            r3 = r3 & r2
            if (r3 == 0) goto La4
            r3 = 0
            r4 = r0
            r5 = r3
        L42:
            if (r4 == 0) goto La4
            boolean r6 = r4 instanceof androidx.compose.ui.node.GlobalPositionAwareModifierNode
            if (r6 == 0) goto L5b
            androidx.compose.ui.node.GlobalPositionAwareModifierNode r4 = (androidx.compose.ui.node.GlobalPositionAwareModifierNode) r4
            r6 = r4
            androidx.compose.ui.node.DelegatableNode r6 = (androidx.compose.ui.node.DelegatableNode) r6
            int r7 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            androidx.compose.ui.node.NodeCoordinator r6 = androidx.compose.ui.node.DelegatableNodeKt.m5297requireCoordinator64DMado(r6, r7)
            androidx.compose.ui.layout.LayoutCoordinates r6 = (androidx.compose.ui.layout.LayoutCoordinates) r6
            r4.onGloballyPositioned(r6)
            goto L9f
        L5b:
            int r6 = r4.getKindSet$ui_release()
            r6 = r6 & r2
            if (r6 == 0) goto L9f
            boolean r6 = r4 instanceof androidx.compose.ui.node.DelegatingNode
            if (r6 == 0) goto L9f
            r6 = r4
            androidx.compose.ui.node.DelegatingNode r6 = (androidx.compose.ui.node.DelegatingNode) r6
            androidx.compose.ui.Modifier$Node r6 = r6.getDelegate$ui_release()
            r7 = 0
            r8 = r7
        L6f:
            r9 = 1
            if (r6 == 0) goto L9c
            int r10 = r6.getKindSet$ui_release()
            r10 = r10 & r2
            if (r10 == 0) goto L97
            int r8 = r8 + 1
            if (r8 != r9) goto L7f
            r4 = r6
            goto L97
        L7f:
            if (r5 != 0) goto L8a
            androidx.compose.runtime.collection.MutableVector r5 = new androidx.compose.runtime.collection.MutableVector
            r9 = 16
            androidx.compose.ui.Modifier$Node[] r9 = new androidx.compose.ui.Modifier.Node[r9]
            r5.<init>(r9, r7)
        L8a:
            if (r4 == 0) goto L92
            if (r5 == 0) goto L91
            r5.add(r4)
        L91:
            r4 = r3
        L92:
            if (r5 == 0) goto L97
            r5.add(r6)
        L97:
            androidx.compose.ui.Modifier$Node r6 = r6.getChild$ui_release()
            goto L6f
        L9c:
            if (r8 != r9) goto L9f
            goto L42
        L9f:
            androidx.compose.ui.Modifier$Node r4 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r5)
            goto L42
        La4:
            int r3 = r0.getAggregateChildKindSet$ui_release()
            r3 = r3 & r2
            if (r3 == 0) goto Lb0
            androidx.compose.ui.Modifier$Node r0 = r0.getChild$ui_release()
            goto L36
        Lb0:
            return
    }

    public final void draw$ui_release(androidx.compose.ui.graphics.Canvas r2, androidx.compose.ui.graphics.layer.GraphicsLayer r3) {
            r1 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r1.getOuterCoordinator$ui_release()
            r0.draw(r2, r3)
            return
    }

    public final void forEachChild(kotlin.jvm.functions.Function1<? super androidx.compose.ui.node.LayoutNode, kotlin.Unit> r5) {
            r4 = this;
            androidx.compose.runtime.collection.MutableVector r0 = r4.get_children$ui_release()
            int r1 = r0.getSize()
            if (r1 <= 0) goto L18
            java.lang.Object[] r0 = r0.getContent()
            r2 = 0
        Lf:
            r3 = r0[r2]
            r5.invoke(r3)
            int r2 = r2 + 1
            if (r2 < r1) goto Lf
        L18:
            return
    }

    public final void forEachChildIndexed(kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super androidx.compose.ui.node.LayoutNode, kotlin.Unit> r6) {
            r5 = this;
            androidx.compose.runtime.collection.MutableVector r0 = r5.get_children$ui_release()
            int r1 = r0.getSize()
            if (r1 <= 0) goto L1c
            java.lang.Object[] r0 = r0.getContent()
            r2 = 0
        Lf:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r4 = r0[r2]
            r6.invoke(r3, r4)
            int r2 = r2 + 1
            if (r2 < r1) goto Lf
        L1c:
            return
    }

    public final void forEachCoordinator$ui_release(kotlin.jvm.functions.Function1<? super androidx.compose.ui.node.LayoutModifierNodeCoordinator, kotlin.Unit> r4) {
            r3 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r3.getOuterCoordinator$ui_release()
            androidx.compose.ui.node.NodeCoordinator r1 = r3.getInnerCoordinator$ui_release()
        L8:
            if (r0 == r1) goto L19
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r2)
            androidx.compose.ui.node.LayoutModifierNodeCoordinator r0 = (androidx.compose.ui.node.LayoutModifierNodeCoordinator) r0
            r4.invoke(r0)
            androidx.compose.ui.node.NodeCoordinator r0 = r0.getWrapped$ui_release()
            goto L8
        L19:
            return
    }

    public final void forEachCoordinatorIncludingInner$ui_release(kotlin.jvm.functions.Function1<? super androidx.compose.ui.node.NodeCoordinator, kotlin.Unit> r4) {
            r3 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r3.getOuterCoordinator$ui_release()
            androidx.compose.ui.node.NodeCoordinator r1 = r3.getInnerCoordinator$ui_release()
            androidx.compose.ui.node.NodeCoordinator r1 = r1.getWrapped$ui_release()
        Lc:
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r2 != 0) goto L1c
            if (r0 == 0) goto L1c
            r4.invoke(r0)
            androidx.compose.ui.node.NodeCoordinator r0 = r0.getWrapped$ui_release()
            goto Lc
        L1c:
            return
    }

    @Override // androidx.compose.ui.layout.Remeasurement
    public void forceRemeasure() {
            r13 = this;
            androidx.compose.ui.node.LayoutNode r0 = r13.lookaheadRoot
            if (r0 == 0) goto Le
            r5 = 5
            r6 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r1 = r13
            requestLookaheadRemeasure$ui_release$default(r1, r2, r3, r4, r5, r6)
            goto L17
        Le:
            r11 = 5
            r12 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r7 = r13
            requestRemeasure$ui_release$default(r7, r8, r9, r10, r11, r12)
        L17:
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r13.layoutDelegate
            androidx.compose.ui.unit.Constraints r0 = r0.m5343getLastConstraintsDWUhwKw()
            if (r0 == 0) goto L2b
            androidx.compose.ui.node.Owner r1 = r13.owner
            if (r1 == 0) goto L35
            long r2 = r0.m6258unboximpl()
            r1.mo5466measureAndLayout0kLqBqw(r13, r2)
            goto L35
        L2b:
            androidx.compose.ui.node.Owner r0 = r13.owner
            if (r0 == 0) goto L35
            r1 = 1
            r2 = 0
            r3 = 0
            androidx.compose.ui.node.Owner.measureAndLayout$default(r0, r3, r1, r2)
        L35:
            return
    }

    public final boolean getAlignmentLinesRequired$ui_release() {
            r3 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r3.layoutDelegate
            androidx.compose.ui.node.AlignmentLinesOwner r1 = r0.getAlignmentLinesOwner$ui_release()
            androidx.compose.ui.node.AlignmentLines r1 = r1.getAlignmentLines()
            boolean r1 = r1.getRequired$ui_release()
            r2 = 1
            if (r1 != 0) goto L25
            androidx.compose.ui.node.AlignmentLinesOwner r0 = r0.getLookaheadAlignmentLinesOwner$ui_release()
            if (r0 == 0) goto L24
            androidx.compose.ui.node.AlignmentLines r0 = r0.getAlignmentLines()
            if (r0 == 0) goto L24
            boolean r0 = r0.getRequired$ui_release()
            if (r0 != r2) goto L24
            goto L25
        L24:
            r2 = 0
        L25:
            return r2
    }

    public final boolean getApplyingModifierOnAttach$ui_release() {
            r1 = this;
            androidx.compose.ui.Modifier r0 = r1.pendingModifier
            if (r0 == 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public final boolean getCanMultiMeasure$ui_release() {
            r1 = this;
            boolean r0 = r1.canMultiMeasure
            return r0
    }

    public final java.util.List<androidx.compose.ui.layout.Measurable> getChildLookaheadMeasurables$ui_release() {
            r1 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r0 = r1.getLookaheadPassDelegate$ui_release()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.util.List r0 = r0.getChildDelegates$ui_release()
            return r0
    }

    public final java.util.List<androidx.compose.ui.layout.Measurable> getChildMeasurables$ui_release() {
            r1 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r0 = r1.getMeasurePassDelegate$ui_release()
            java.util.List r0 = r0.getChildDelegates$ui_release()
            return r0
    }

    public final java.util.List<androidx.compose.ui.node.LayoutNode> getChildren$ui_release() {
            r1 = this;
            androidx.compose.runtime.collection.MutableVector r0 = r1.get_children$ui_release()
            java.util.List r0 = r0.asMutableList()
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsConfiguration getCollapsedSemantics$ui_release() {
            r3 = this;
            boolean r0 = r3.isAttached()
            if (r0 == 0) goto L4c
            boolean r0 = r3.isDeactivated()
            if (r0 == 0) goto Ld
            goto L4c
        Ld:
            androidx.compose.ui.node.NodeChain r0 = r3.nodes
            r1 = 8
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            boolean r0 = r0.m5371hasH91voCI$ui_release(r1)
            if (r0 == 0) goto L49
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r3._collapsedSemantics
            if (r0 == 0) goto L20
            goto L49
        L20:
            kotlin.jvm.internal.Ref$ObjectRef r0 = new kotlin.jvm.internal.Ref$ObjectRef
            r0.<init>()
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = new androidx.compose.ui.semantics.SemanticsConfiguration
            r1.<init>()
            r0.element = r1
            androidx.compose.ui.node.Owner r1 = androidx.compose.ui.node.LayoutNodeKt.requireOwner(r3)
            androidx.compose.ui.node.OwnerSnapshotObserver r1 = r1.getSnapshotObserver()
            androidx.compose.ui.node.LayoutNode$collapsedSemantics$1 r2 = new androidx.compose.ui.node.LayoutNode$collapsedSemantics$1
            r2.<init>(r3, r0)
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            r1.observeSemanticsReads$ui_release(r3, r2)
            T r1 = r0.element
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = (androidx.compose.ui.semantics.SemanticsConfiguration) r1
            r3._collapsedSemantics = r1
            T r0 = r0.element
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = (androidx.compose.ui.semantics.SemanticsConfiguration) r0
            return r0
        L49:
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r3._collapsedSemantics
            return r0
        L4c:
            r0 = 0
            return r0
    }

    @Override // androidx.compose.ui.node.ComposeUiNode
    public int getCompositeKeyHash() {
            r1 = this;
            int r0 = r1.compositeKeyHash
            return r0
    }

    @Override // androidx.compose.ui.node.ComposeUiNode
    public androidx.compose.runtime.CompositionLocalMap getCompositionLocalMap() {
            r1 = this;
            androidx.compose.runtime.CompositionLocalMap r0 = r1.compositionLocalMap
            return r0
    }

    @Override // androidx.compose.ui.layout.LayoutInfo
    public androidx.compose.ui.layout.LayoutCoordinates getCoordinates() {
            r1 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r1.getInnerCoordinator$ui_release()
            androidx.compose.ui.layout.LayoutCoordinates r0 = (androidx.compose.ui.layout.LayoutCoordinates) r0
            return r0
    }

    @Override // androidx.compose.ui.layout.LayoutInfo, androidx.compose.ui.node.ComposeUiNode
    public androidx.compose.ui.unit.Density getDensity() {
            r1 = this;
            androidx.compose.ui.unit.Density r0 = r1.density
            return r0
    }

    public final int getDepth$ui_release() {
            r1 = this;
            int r0 = r1.depth
            return r0
    }

    public final java.util.List<androidx.compose.ui.node.LayoutNode> getFoldedChildren$ui_release() {
            r1 = this;
            androidx.compose.ui.node.MutableVectorWithMutationTracking<androidx.compose.ui.node.LayoutNode> r0 = r1._foldedChildren
            java.util.List r0 = r0.asList()
            return r0
    }

    public final boolean getHasFixedInnerContentConstraints$ui_release() {
            r3 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r3.getInnerCoordinator$ui_release()
            long r0 = r0.m5394getLastMeasurementConstraintsmsEJaDk$ui_release()
            boolean r2 = androidx.compose.ui.unit.Constraints.m6250getHasFixedWidthimpl(r0)
            if (r2 == 0) goto L16
            boolean r0 = androidx.compose.ui.unit.Constraints.m6249getHasFixedHeightimpl(r0)
            if (r0 == 0) goto L16
            r0 = 1
            goto L17
        L16:
            r0 = 0
        L17:
            return r0
    }

    @Override // androidx.compose.ui.layout.LayoutInfo
    public int getHeight() {
            r1 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r1.layoutDelegate
            int r0 = r0.getHeight$ui_release()
            return r0
    }

    public final androidx.compose.ui.node.NodeCoordinator getInnerCoordinator$ui_release() {
            r1 = this;
            androidx.compose.ui.node.NodeChain r0 = r1.nodes
            androidx.compose.ui.node.InnerNodeCoordinator r0 = r0.getInnerCoordinator$ui_release()
            androidx.compose.ui.node.NodeCoordinator r0 = (androidx.compose.ui.node.NodeCoordinator) r0
            return r0
    }

    public final boolean getInnerLayerCoordinatorIsDirty$ui_release() {
            r1 = this;
            boolean r0 = r1.innerLayerCoordinatorIsDirty
            return r0
    }

    @Override // androidx.compose.ui.node.InteroperableComposeUiNode
    public android.view.View getInteropView() {
            r1 = this;
            androidx.compose.ui.viewinterop.AndroidViewHolder r0 = r1.interopViewFactoryHolder
            if (r0 == 0) goto L9
            android.view.View r0 = r0.getInteropView()
            goto La
        L9:
            r0 = 0
        La:
            return r0
    }

    public final androidx.compose.ui.viewinterop.AndroidViewHolder getInteropViewFactoryHolder$ui_release() {
            r1 = this;
            androidx.compose.ui.viewinterop.AndroidViewHolder r0 = r1.interopViewFactoryHolder
            return r0
    }

    public final androidx.compose.ui.node.LayoutNode.UsageByParent getIntrinsicsUsageByParent$ui_release() {
            r1 = this;
            androidx.compose.ui.node.LayoutNode$UsageByParent r0 = r1.intrinsicsUsageByParent
            return r0
    }

    public final androidx.compose.ui.node.LayoutNodeLayoutDelegate getLayoutDelegate$ui_release() {
            r1 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r1.layoutDelegate
            return r0
    }

    @Override // androidx.compose.ui.layout.LayoutInfo, androidx.compose.ui.node.ComposeUiNode
    public androidx.compose.ui.unit.LayoutDirection getLayoutDirection() {
            r1 = this;
            androidx.compose.ui.unit.LayoutDirection r0 = r1.layoutDirection
            return r0
    }

    public final boolean getLayoutPending$ui_release() {
            r1 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r1.layoutDelegate
            boolean r0 = r0.getLayoutPending$ui_release()
            return r0
    }

    public final androidx.compose.ui.node.LayoutNode.LayoutState getLayoutState$ui_release() {
            r1 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r1.layoutDelegate
            androidx.compose.ui.node.LayoutNode$LayoutState r0 = r0.getLayoutState$ui_release()
            return r0
    }

    public final boolean getLookaheadLayoutPending$ui_release() {
            r1 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r1.layoutDelegate
            boolean r0 = r0.getLookaheadLayoutPending$ui_release()
            return r0
    }

    public final boolean getLookaheadMeasurePending$ui_release() {
            r1 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r1.layoutDelegate
            boolean r0 = r0.getLookaheadMeasurePending$ui_release()
            return r0
    }

    public final androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate getLookaheadPassDelegate$ui_release() {
            r1 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r1.layoutDelegate
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r0 = r0.getLookaheadPassDelegate$ui_release()
            return r0
    }

    public final androidx.compose.ui.node.LayoutNode getLookaheadRoot$ui_release() {
            r1 = this;
            androidx.compose.ui.node.LayoutNode r0 = r1.lookaheadRoot
            return r0
    }

    public final androidx.compose.ui.node.LayoutNodeDrawScope getMDrawScope$ui_release() {
            r1 = this;
            androidx.compose.ui.node.Owner r0 = androidx.compose.ui.node.LayoutNodeKt.requireOwner(r1)
            androidx.compose.ui.node.LayoutNodeDrawScope r0 = r0.getSharedDrawScope()
            return r0
    }

    public final androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate getMeasurePassDelegate$ui_release() {
            r1 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r1.layoutDelegate
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r0 = r0.getMeasurePassDelegate$ui_release()
            return r0
    }

    public final boolean getMeasurePending$ui_release() {
            r1 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r1.layoutDelegate
            boolean r0 = r0.getMeasurePending$ui_release()
            return r0
    }

    @Override // androidx.compose.ui.node.ComposeUiNode
    public androidx.compose.ui.layout.MeasurePolicy getMeasurePolicy() {
            r1 = this;
            androidx.compose.ui.layout.MeasurePolicy r0 = r1.measurePolicy
            return r0
    }

    public final androidx.compose.ui.node.LayoutNode.UsageByParent getMeasuredByParent$ui_release() {
            r1 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r0 = r1.getMeasurePassDelegate$ui_release()
            androidx.compose.ui.node.LayoutNode$UsageByParent r0 = r0.getMeasuredByParent$ui_release()
            return r0
    }

    public final androidx.compose.ui.node.LayoutNode.UsageByParent getMeasuredByParentInLookahead$ui_release() {
            r1 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r0 = r1.getLookaheadPassDelegate$ui_release()
            if (r0 == 0) goto Lc
            androidx.compose.ui.node.LayoutNode$UsageByParent r0 = r0.getMeasuredByParent$ui_release()
            if (r0 != 0) goto Le
        Lc:
            androidx.compose.ui.node.LayoutNode$UsageByParent r0 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
        Le:
            return r0
    }

    @Override // androidx.compose.ui.node.ComposeUiNode
    public androidx.compose.ui.Modifier getModifier() {
            r1 = this;
            androidx.compose.ui.Modifier r0 = r1._modifier
            return r0
    }

    @Override // androidx.compose.ui.layout.LayoutInfo
    public java.util.List<androidx.compose.ui.layout.ModifierInfo> getModifierInfo() {
            r1 = this;
            androidx.compose.ui.node.NodeChain r0 = r1.nodes
            java.util.List r0 = r0.getModifierInfo()
            return r0
    }

    public final boolean getNeedsOnPositionedDispatch$ui_release() {
            r1 = this;
            boolean r0 = r1.needsOnPositionedDispatch
            return r0
    }

    public final androidx.compose.ui.node.NodeChain getNodes$ui_release() {
            r1 = this;
            androidx.compose.ui.node.NodeChain r0 = r1.nodes
            return r0
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.ui.node.Owner, kotlin.Unit> getOnAttach$ui_release() {
            r1 = this;
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.node.Owner, kotlin.Unit> r0 = r1.onAttach
            return r0
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.ui.node.Owner, kotlin.Unit> getOnDetach$ui_release() {
            r1 = this;
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.node.Owner, kotlin.Unit> r0 = r1.onDetach
            return r0
    }

    public final androidx.compose.ui.node.NodeCoordinator getOuterCoordinator$ui_release() {
            r1 = this;
            androidx.compose.ui.node.NodeChain r0 = r1.nodes
            androidx.compose.ui.node.NodeCoordinator r0 = r0.getOuterCoordinator$ui_release()
            return r0
    }

    public final androidx.compose.ui.node.Owner getOwner$ui_release() {
            r1 = this;
            androidx.compose.ui.node.Owner r0 = r1.owner
            return r0
    }

    public final androidx.compose.ui.node.LayoutNode getParent$ui_release() {
            r3 = this;
            androidx.compose.ui.node.LayoutNode r0 = r3._foldedParent
        L2:
            if (r0 == 0) goto Lc
            boolean r1 = r0.isVirtual
            r2 = 1
            if (r1 != r2) goto Lc
            androidx.compose.ui.node.LayoutNode r0 = r0._foldedParent
            goto L2
        Lc:
            return r0
    }

    @Override // androidx.compose.ui.layout.LayoutInfo
    public androidx.compose.ui.layout.LayoutInfo getParentInfo() {
            r1 = this;
            androidx.compose.ui.node.LayoutNode r0 = r1.getParent$ui_release()
            androidx.compose.ui.layout.LayoutInfo r0 = (androidx.compose.ui.layout.LayoutInfo) r0
            return r0
    }

    public final int getPlaceOrder$ui_release() {
            r1 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r0 = r1.getMeasurePassDelegate$ui_release()
            int r0 = r0.getPlaceOrder$ui_release()
            return r0
    }

    @Override // androidx.compose.ui.layout.LayoutInfo
    public int getSemanticsId() {
            r1 = this;
            int r0 = r1.semanticsId
            return r0
    }

    public final androidx.compose.ui.layout.LayoutNodeSubcompositionsState getSubcompositionsState$ui_release() {
            r1 = this;
            androidx.compose.ui.layout.LayoutNodeSubcompositionsState r0 = r1.subcompositionsState
            return r0
    }

    @Override // androidx.compose.ui.layout.LayoutInfo, androidx.compose.ui.node.ComposeUiNode
    public androidx.compose.ui.platform.ViewConfiguration getViewConfiguration() {
            r1 = this;
            androidx.compose.ui.platform.ViewConfiguration r0 = r1.viewConfiguration
            return r0
    }

    @Override // androidx.compose.ui.layout.LayoutInfo
    public int getWidth() {
            r1 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r1.layoutDelegate
            int r0 = r0.getWidth$ui_release()
            return r0
    }

    public final androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.LayoutNode> getZSortedChildren() {
            r3 = this;
            boolean r0 = r3.zSortedChildrenInvalidated
            if (r0 == 0) goto L20
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.LayoutNode> r0 = r3._zSortedChildren
            r0.clear()
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.LayoutNode> r0 = r3._zSortedChildren
            androidx.compose.runtime.collection.MutableVector r1 = r3.get_children$ui_release()
            int r2 = r0.getSize()
            r0.addAll(r2, r1)
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.LayoutNode> r0 = r3._zSortedChildren
            java.util.Comparator<androidx.compose.ui.node.LayoutNode> r1 = androidx.compose.ui.node.LayoutNode.ZComparator
            r0.sortWith(r1)
            r0 = 0
            r3.zSortedChildrenInvalidated = r0
        L20:
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.LayoutNode> r0 = r3._zSortedChildren
            return r0
    }

    public final androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.LayoutNode> get_children$ui_release() {
            r1 = this;
            r1.updateChildrenIfDirty$ui_release()
            int r0 = r1.virtualChildrenCount
            if (r0 != 0) goto Le
            androidx.compose.ui.node.MutableVectorWithMutationTracking<androidx.compose.ui.node.LayoutNode> r0 = r1._foldedChildren
            androidx.compose.runtime.collection.MutableVector r0 = r0.getVector()
            goto L13
        Le:
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.LayoutNode> r0 = r1._unfoldedChildren
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
        L13:
            return r0
    }

    /* renamed from: hitTest-M_7yMNQ$ui_release  reason: not valid java name */
    public final void m5327hitTestM_7yMNQ$ui_release(long r14, androidx.compose.ui.node.HitTestResult r16, boolean r17, boolean r18) {
            r13 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r13.getOuterCoordinator$ui_release()
            r4 = 2
            r5 = 0
            r3 = 0
            r1 = r14
            long r8 = androidx.compose.ui.node.NodeCoordinator.m5381fromParentPosition8S9VItk$default(r0, r1, r3, r4, r5)
            androidx.compose.ui.node.NodeCoordinator r6 = r13.getOuterCoordinator$ui_release()
            androidx.compose.ui.node.NodeCoordinator$Companion r0 = androidx.compose.ui.node.NodeCoordinator.Companion
            androidx.compose.ui.node.NodeCoordinator$HitTestSource r7 = r0.getPointerInputSource()
            r10 = r16
            r11 = r17
            r12 = r18
            r6.m5397hitTestYqVAtuI(r7, r8, r10, r11, r12)
            return
    }

    /* renamed from: hitTestSemantics-M_7yMNQ$ui_release  reason: not valid java name */
    public final void m5328hitTestSemanticsM_7yMNQ$ui_release(long r14, androidx.compose.ui.node.HitTestResult r16, boolean r17, boolean r18) {
            r13 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r13.getOuterCoordinator$ui_release()
            r4 = 2
            r5 = 0
            r3 = 0
            r1 = r14
            long r8 = androidx.compose.ui.node.NodeCoordinator.m5381fromParentPosition8S9VItk$default(r0, r1, r3, r4, r5)
            androidx.compose.ui.node.NodeCoordinator r6 = r13.getOuterCoordinator$ui_release()
            androidx.compose.ui.node.NodeCoordinator$Companion r0 = androidx.compose.ui.node.NodeCoordinator.Companion
            androidx.compose.ui.node.NodeCoordinator$HitTestSource r7 = r0.getSemanticsSource()
            r11 = 1
            r10 = r16
            r12 = r18
            r6.m5397hitTestYqVAtuI(r7, r8, r10, r11, r12)
            return
    }

    public final void ignoreRemeasureRequests$ui_release(kotlin.jvm.functions.Function0<kotlin.Unit> r2) {
            r1 = this;
            r0 = 1
            access$setIgnoreRemeasureRequests$p(r1, r0)
            r2.invoke()
            r2 = 0
            access$setIgnoreRemeasureRequests$p(r1, r2)
            return
    }

    public final void insertAt$ui_release(int r8, androidx.compose.ui.node.LayoutNode r9) {
            r7 = this;
            androidx.compose.ui.node.LayoutNode r0 = r9._foldedParent
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L8
            r0 = r2
            goto L9
        L8:
            r0 = r1
        L9:
            java.lang.String r3 = " Other tree: "
            java.lang.String r4 = "Cannot insert "
            r5 = 0
            if (r0 != 0) goto L40
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r4)
            java.lang.StringBuilder r0 = r0.append(r9)
            java.lang.String r6 = " because it already has a parent. This tree: "
            java.lang.StringBuilder r0 = r0.append(r6)
            java.lang.String r6 = debugTreeToString$default(r7, r1, r2, r5)
            java.lang.StringBuilder r0 = r0.append(r6)
            java.lang.StringBuilder r0 = r0.append(r3)
            androidx.compose.ui.node.LayoutNode r6 = r9._foldedParent
            if (r6 == 0) goto L34
            java.lang.String r6 = debugTreeToString$default(r6, r1, r2, r5)
            goto L35
        L34:
            r6 = r5
        L35:
            java.lang.StringBuilder r0 = r0.append(r6)
            java.lang.String r0 = r0.toString()
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        L40:
            androidx.compose.ui.node.Owner r0 = r9.owner
            if (r0 != 0) goto L46
            r0 = r2
            goto L47
        L46:
            r0 = r1
        L47:
            if (r0 != 0) goto L73
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r4)
            java.lang.StringBuilder r0 = r0.append(r9)
            java.lang.String r4 = " because it already has an owner. This tree: "
            java.lang.StringBuilder r0 = r0.append(r4)
            java.lang.String r4 = debugTreeToString$default(r7, r1, r2, r5)
            java.lang.StringBuilder r0 = r0.append(r4)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r1 = debugTreeToString$default(r9, r1, r2, r5)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        L73:
            r9._foldedParent = r7
            androidx.compose.ui.node.MutableVectorWithMutationTracking<androidx.compose.ui.node.LayoutNode> r0 = r7._foldedChildren
            r0.add(r8, r9)
            r7.onZSortedChildrenInvalidated$ui_release()
            boolean r8 = r9.isVirtual
            if (r8 == 0) goto L86
            int r8 = r7.virtualChildrenCount
            int r8 = r8 + r2
            r7.virtualChildrenCount = r8
        L86:
            r7.invalidateUnfoldedVirtualChildren()
            androidx.compose.ui.node.Owner r8 = r7.owner
            if (r8 == 0) goto L90
            r9.attach$ui_release(r8)
        L90:
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r8 = r9.layoutDelegate
            int r8 = r8.getChildrenAccessingCoordinatesDuringPlacement()
            if (r8 <= 0) goto La2
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r8 = r7.layoutDelegate
            int r9 = r8.getChildrenAccessingCoordinatesDuringPlacement()
            int r9 = r9 + r2
            r8.setChildrenAccessingCoordinatesDuringPlacement(r9)
        La2:
            return
    }

    public final void invalidateLayer$ui_release() {
            r1 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r1.getInnerLayerCoordinator()
            if (r0 == 0) goto La
            r0.invalidateLayer()
            goto L13
        La:
            androidx.compose.ui.node.LayoutNode r0 = r1.getParent$ui_release()
            if (r0 == 0) goto L13
            r0.invalidateLayer$ui_release()
        L13:
            return
    }

    public final void invalidateLayers$ui_release() {
            r3 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r3.getOuterCoordinator$ui_release()
            androidx.compose.ui.node.NodeCoordinator r1 = r3.getInnerCoordinator$ui_release()
        L8:
            if (r0 == r1) goto L1f
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r2)
            androidx.compose.ui.node.LayoutModifierNodeCoordinator r0 = (androidx.compose.ui.node.LayoutModifierNodeCoordinator) r0
            androidx.compose.ui.node.OwnedLayer r2 = r0.getLayer()
            if (r2 == 0) goto L1a
            r2.invalidate()
        L1a:
            androidx.compose.ui.node.NodeCoordinator r0 = r0.getWrapped$ui_release()
            goto L8
        L1f:
            androidx.compose.ui.node.NodeCoordinator r0 = r3.getInnerCoordinator$ui_release()
            androidx.compose.ui.node.OwnedLayer r0 = r0.getLayer()
            if (r0 == 0) goto L2c
            r0.invalidate()
        L2c:
            return
    }

    public final void invalidateMeasurements$ui_release() {
            r13 = this;
            androidx.compose.ui.node.LayoutNode r0 = r13.lookaheadRoot
            if (r0 == 0) goto Le
            r5 = 7
            r6 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r1 = r13
            requestLookaheadRemeasure$ui_release$default(r1, r2, r3, r4, r5, r6)
            goto L17
        Le:
            r11 = 7
            r12 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r7 = r13
            requestRemeasure$ui_release$default(r7, r8, r9, r10, r11, r12)
        L17:
            return
    }

    public final void invalidateOnPositioned$ui_release() {
            r1 = this;
            boolean r0 = r1.getLayoutPending$ui_release()
            if (r0 != 0) goto L18
            boolean r0 = r1.getMeasurePending$ui_release()
            if (r0 != 0) goto L18
            boolean r0 = r1.needsOnPositionedDispatch
            if (r0 == 0) goto L11
            goto L18
        L11:
            androidx.compose.ui.node.Owner r0 = androidx.compose.ui.node.LayoutNodeKt.requireOwner(r1)
            r0.requestOnPositionedCallback(r1)
        L18:
            return
    }

    public final void invalidateParentData$ui_release() {
            r1 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r1.layoutDelegate
            r0.invalidateParentData()
            return
    }

    public final void invalidateSemantics$ui_release() {
            r1 = this;
            r0 = 0
            r1._collapsedSemantics = r0
            androidx.compose.ui.node.Owner r0 = androidx.compose.ui.node.LayoutNodeKt.requireOwner(r1)
            r0.onSemanticsChange()
            return
    }

    public final void invalidateSubtree(boolean r11) {
            r10 = this;
            if (r11 == 0) goto Lb
            androidx.compose.ui.node.LayoutNode r11 = r10.getParent$ui_release()
            if (r11 == 0) goto Lb
            r11.invalidateLayer$ui_release()
        Lb:
            r10.invalidateSemantics$ui_release()
            r4 = 7
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r0 = r10
            requestRemeasure$ui_release$default(r0, r1, r2, r3, r4, r5)
            androidx.compose.ui.node.NodeChain r11 = r10.nodes
            r0 = 2
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            int r2 = androidx.compose.ui.node.NodeChain.access$getAggregateChildKindSet(r11)
            r2 = r2 & r1
            r3 = 1
            r4 = 0
            if (r2 == 0) goto La6
            androidx.compose.ui.Modifier$Node r11 = r11.getHead$ui_release()
        L2b:
            if (r11 == 0) goto La6
            int r2 = r11.getKindSet$ui_release()
            r2 = r2 & r1
            if (r2 == 0) goto L9a
            r2 = 0
            r5 = r11
            r6 = r2
        L37:
            if (r5 == 0) goto L9a
            boolean r7 = r5 instanceof androidx.compose.ui.node.LayoutModifierNode
            if (r7 == 0) goto L53
            androidx.compose.ui.node.LayoutModifierNode r5 = (androidx.compose.ui.node.LayoutModifierNode) r5
            androidx.compose.ui.node.DelegatableNode r5 = (androidx.compose.ui.node.DelegatableNode) r5
            int r7 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            androidx.compose.ui.node.NodeCoordinator r5 = androidx.compose.ui.node.DelegatableNodeKt.m5297requireCoordinator64DMado(r5, r7)
            androidx.compose.ui.node.OwnedLayer r5 = r5.getLayer()
            if (r5 == 0) goto L95
            r5.invalidate()
            goto L95
        L53:
            int r7 = r5.getKindSet$ui_release()
            r7 = r7 & r1
            if (r7 == 0) goto L95
            boolean r7 = r5 instanceof androidx.compose.ui.node.DelegatingNode
            if (r7 == 0) goto L95
            r7 = r5
            androidx.compose.ui.node.DelegatingNode r7 = (androidx.compose.ui.node.DelegatingNode) r7
            androidx.compose.ui.Modifier$Node r7 = r7.getDelegate$ui_release()
            r8 = r4
        L66:
            if (r7 == 0) goto L92
            int r9 = r7.getKindSet$ui_release()
            r9 = r9 & r1
            if (r9 == 0) goto L8d
            int r8 = r8 + 1
            if (r8 != r3) goto L75
            r5 = r7
            goto L8d
        L75:
            if (r6 != 0) goto L80
            androidx.compose.runtime.collection.MutableVector r6 = new androidx.compose.runtime.collection.MutableVector
            r9 = 16
            androidx.compose.ui.Modifier$Node[] r9 = new androidx.compose.ui.Modifier.Node[r9]
            r6.<init>(r9, r4)
        L80:
            if (r5 == 0) goto L88
            if (r6 == 0) goto L87
            r6.add(r5)
        L87:
            r5 = r2
        L88:
            if (r6 == 0) goto L8d
            r6.add(r7)
        L8d:
            androidx.compose.ui.Modifier$Node r7 = r7.getChild$ui_release()
            goto L66
        L92:
            if (r8 != r3) goto L95
            goto L37
        L95:
            androidx.compose.ui.Modifier$Node r5 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r6)
            goto L37
        L9a:
            int r2 = r11.getAggregateChildKindSet$ui_release()
            r2 = r2 & r1
            if (r2 == 0) goto La6
            androidx.compose.ui.Modifier$Node r11 = r11.getChild$ui_release()
            goto L2b
        La6:
            androidx.compose.runtime.collection.MutableVector r11 = r10.get_children$ui_release()
            int r0 = r11.getSize()
            if (r0 <= 0) goto Lbf
            java.lang.Object[] r11 = r11.getContent()
            r1 = r4
        Lb5:
            r2 = r11[r1]
            androidx.compose.ui.node.LayoutNode r2 = (androidx.compose.ui.node.LayoutNode) r2
            r2.invalidateSubtree(r4)
            int r1 = r1 + r3
            if (r1 < r0) goto Lb5
        Lbf:
            return
    }

    @Override // androidx.compose.ui.layout.LayoutInfo
    public boolean isAttached() {
            r1 = this;
            androidx.compose.ui.node.Owner r0 = r1.owner
            if (r0 == 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    @Override // androidx.compose.ui.layout.LayoutInfo
    public boolean isDeactivated() {
            r1 = this;
            boolean r0 = r1.isDeactivated
            return r0
    }

    @Override // androidx.compose.ui.layout.LayoutInfo
    public boolean isPlaced() {
            r1 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r0 = r1.getMeasurePassDelegate$ui_release()
            boolean r0 = r0.isPlaced()
            return r0
    }

    public final boolean isPlacedByParent() {
            r1 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r0 = r1.getMeasurePassDelegate$ui_release()
            boolean r0 = r0.isPlacedByParent()
            return r0
    }

    public final java.lang.Boolean isPlacedInLookahead() {
            r1 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r0 = r1.getLookaheadPassDelegate$ui_release()
            if (r0 == 0) goto Lf
            boolean r0 = r0.isPlaced()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            goto L10
        Lf:
            r0 = 0
        L10:
            return r0
    }

    @Override // androidx.compose.ui.node.OwnerScope
    public boolean isValidOwnerScope() {
            r1 = this;
            boolean r0 = r1.isAttached()
            return r0
    }

    public final boolean isVirtualLookaheadRoot$ui_release() {
            r1 = this;
            boolean r0 = r1.isVirtualLookaheadRoot
            return r0
    }

    /* renamed from: lookaheadRemeasure-_Sx5XlM$ui_release  reason: not valid java name */
    public final boolean m5329lookaheadRemeasure_Sx5XlM$ui_release(androidx.compose.ui.unit.Constraints r4) {
            r3 = this;
            if (r4 == 0) goto L16
            androidx.compose.ui.node.LayoutNode r0 = r3.lookaheadRoot
            if (r0 == 0) goto L16
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r0 = r3.getLookaheadPassDelegate$ui_release()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            long r1 = r4.m6258unboximpl()
            boolean r4 = r0.m5348remeasureBRTryo0(r1)
            goto L17
        L16:
            r4 = 0
        L17:
            return r4
    }

    public final void lookaheadReplace$ui_release() {
            r2 = this;
            androidx.compose.ui.node.LayoutNode$UsageByParent r0 = r2.intrinsicsUsageByParent
            androidx.compose.ui.node.LayoutNode$UsageByParent r1 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
            if (r0 != r1) goto L9
            r2.clearSubtreePlacementIntrinsicsUsage()
        L9:
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r0 = r2.getLookaheadPassDelegate$ui_release()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r0.replace()
            return
    }

    public final void markLayoutPending$ui_release() {
            r1 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r1.layoutDelegate
            r0.markLayoutPending$ui_release()
            return
    }

    public final void markLookaheadLayoutPending$ui_release() {
            r1 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r1.layoutDelegate
            r0.markLookaheadLayoutPending$ui_release()
            return
    }

    public final void markLookaheadMeasurePending$ui_release() {
            r1 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r1.layoutDelegate
            r0.markLookaheadMeasurePending$ui_release()
            return
    }

    public final void markMeasurePending$ui_release() {
            r1 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r1.layoutDelegate
            r0.markMeasurePending$ui_release()
            return
    }

    public final int maxIntrinsicHeight(int r2) {
            r1 = this;
            androidx.compose.ui.node.IntrinsicsPolicy r0 = r1.getOrCreateIntrinsicsPolicy()
            int r2 = r0.maxIntrinsicHeight(r2)
            return r2
    }

    public final int maxIntrinsicWidth(int r2) {
            r1 = this;
            androidx.compose.ui.node.IntrinsicsPolicy r0 = r1.getOrCreateIntrinsicsPolicy()
            int r2 = r0.maxIntrinsicWidth(r2)
            return r2
    }

    public final int maxLookaheadIntrinsicHeight(int r2) {
            r1 = this;
            androidx.compose.ui.node.IntrinsicsPolicy r0 = r1.getOrCreateIntrinsicsPolicy()
            int r2 = r0.maxLookaheadIntrinsicHeight(r2)
            return r2
    }

    public final int maxLookaheadIntrinsicWidth(int r2) {
            r1 = this;
            androidx.compose.ui.node.IntrinsicsPolicy r0 = r1.getOrCreateIntrinsicsPolicy()
            int r2 = r0.maxLookaheadIntrinsicWidth(r2)
            return r2
    }

    public final int minIntrinsicHeight(int r2) {
            r1 = this;
            androidx.compose.ui.node.IntrinsicsPolicy r0 = r1.getOrCreateIntrinsicsPolicy()
            int r2 = r0.minIntrinsicHeight(r2)
            return r2
    }

    public final int minIntrinsicWidth(int r2) {
            r1 = this;
            androidx.compose.ui.node.IntrinsicsPolicy r0 = r1.getOrCreateIntrinsicsPolicy()
            int r2 = r0.minIntrinsicWidth(r2)
            return r2
    }

    public final int minLookaheadIntrinsicHeight(int r2) {
            r1 = this;
            androidx.compose.ui.node.IntrinsicsPolicy r0 = r1.getOrCreateIntrinsicsPolicy()
            int r2 = r0.minLookaheadIntrinsicHeight(r2)
            return r2
    }

    public final int minLookaheadIntrinsicWidth(int r2) {
            r1 = this;
            androidx.compose.ui.node.IntrinsicsPolicy r0 = r1.getOrCreateIntrinsicsPolicy()
            int r2 = r0.minLookaheadIntrinsicWidth(r2)
            return r2
    }

    public final void move$ui_release(int r5, int r6, int r7) {
            r4 = this;
            if (r5 != r6) goto L3
            return
        L3:
            r0 = 0
        L4:
            if (r0 >= r7) goto L25
            if (r5 <= r6) goto Lb
            int r1 = r5 + r0
            goto Lc
        Lb:
            r1 = r5
        Lc:
            if (r5 <= r6) goto L11
            int r2 = r6 + r0
            goto L15
        L11:
            int r2 = r6 + r7
            int r2 = r2 + (-2)
        L15:
            androidx.compose.ui.node.MutableVectorWithMutationTracking<androidx.compose.ui.node.LayoutNode> r3 = r4._foldedChildren
            java.lang.Object r1 = r3.removeAt(r1)
            androidx.compose.ui.node.LayoutNode r1 = (androidx.compose.ui.node.LayoutNode) r1
            androidx.compose.ui.node.MutableVectorWithMutationTracking<androidx.compose.ui.node.LayoutNode> r3 = r4._foldedChildren
            r3.add(r2, r1)
            int r0 = r0 + 1
            goto L4
        L25:
            r4.onZSortedChildrenInvalidated$ui_release()
            r4.invalidateUnfoldedVirtualChildren()
            r4.invalidateMeasurements$ui_release()
            return
    }

    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    public void onDeactivate() {
            r1 = this;
            androidx.compose.ui.viewinterop.AndroidViewHolder r0 = r1.interopViewFactoryHolder
            if (r0 == 0) goto L7
            r0.onDeactivate()
        L7:
            androidx.compose.ui.layout.LayoutNodeSubcompositionsState r0 = r1.subcompositionsState
            if (r0 == 0) goto Le
            r0.onDeactivate()
        Le:
            r0 = 1
            r1.isDeactivated = r0
            r1.resetModifierState()
            boolean r0 = r1.isAttached()
            if (r0 == 0) goto L1d
            r1.invalidateSemantics$ui_release()
        L1d:
            return
    }

    @Override // androidx.compose.ui.node.Owner.OnLayoutCompletedListener
    public void onLayoutComplete() {
            r11 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r11.getInnerCoordinator$ui_release()
            r1 = 128(0x80, float:1.8E-43)
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            boolean r2 = androidx.compose.ui.node.NodeKindKt.m5419getIncludeSelfInTraversalH91voCI(r1)
            androidx.compose.ui.Modifier$Node r3 = r0.getTail()
            if (r2 == 0) goto L15
            goto L1d
        L15:
            androidx.compose.ui.Modifier$Node r3 = r3.getParent$ui_release()
            if (r3 != 0) goto L1d
            goto L96
        L1d:
            androidx.compose.ui.Modifier$Node r0 = androidx.compose.ui.node.NodeCoordinator.access$headNode(r0, r2)
        L21:
            if (r0 == 0) goto L96
            int r2 = r0.getAggregateChildKindSet$ui_release()
            r2 = r2 & r1
            if (r2 == 0) goto L96
            int r2 = r0.getKindSet$ui_release()
            r2 = r2 & r1
            if (r2 == 0) goto L8f
            r2 = 0
            r4 = r0
            r5 = r2
        L34:
            if (r4 == 0) goto L8f
            boolean r6 = r4 instanceof androidx.compose.ui.node.LayoutAwareModifierNode
            if (r6 == 0) goto L46
            androidx.compose.ui.node.LayoutAwareModifierNode r4 = (androidx.compose.ui.node.LayoutAwareModifierNode) r4
            androidx.compose.ui.node.NodeCoordinator r6 = r11.getInnerCoordinator$ui_release()
            androidx.compose.ui.layout.LayoutCoordinates r6 = (androidx.compose.ui.layout.LayoutCoordinates) r6
            r4.onPlaced(r6)
            goto L8a
        L46:
            int r6 = r4.getKindSet$ui_release()
            r6 = r6 & r1
            if (r6 == 0) goto L8a
            boolean r6 = r4 instanceof androidx.compose.ui.node.DelegatingNode
            if (r6 == 0) goto L8a
            r6 = r4
            androidx.compose.ui.node.DelegatingNode r6 = (androidx.compose.ui.node.DelegatingNode) r6
            androidx.compose.ui.Modifier$Node r6 = r6.getDelegate$ui_release()
            r7 = 0
            r8 = r7
        L5a:
            r9 = 1
            if (r6 == 0) goto L87
            int r10 = r6.getKindSet$ui_release()
            r10 = r10 & r1
            if (r10 == 0) goto L82
            int r8 = r8 + 1
            if (r8 != r9) goto L6a
            r4 = r6
            goto L82
        L6a:
            if (r5 != 0) goto L75
            androidx.compose.runtime.collection.MutableVector r5 = new androidx.compose.runtime.collection.MutableVector
            r9 = 16
            androidx.compose.ui.Modifier$Node[] r9 = new androidx.compose.ui.Modifier.Node[r9]
            r5.<init>(r9, r7)
        L75:
            if (r4 == 0) goto L7d
            if (r5 == 0) goto L7c
            r5.add(r4)
        L7c:
            r4 = r2
        L7d:
            if (r5 == 0) goto L82
            r5.add(r6)
        L82:
            androidx.compose.ui.Modifier$Node r6 = r6.getChild$ui_release()
            goto L5a
        L87:
            if (r8 != r9) goto L8a
            goto L34
        L8a:
            androidx.compose.ui.Modifier$Node r4 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r5)
            goto L34
        L8f:
            if (r0 == r3) goto L96
            androidx.compose.ui.Modifier$Node r0 = r0.getChild$ui_release()
            goto L21
        L96:
            return
    }

    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    public void onRelease() {
            r3 = this;
            androidx.compose.ui.viewinterop.AndroidViewHolder r0 = r3.interopViewFactoryHolder
            if (r0 == 0) goto L7
            r0.onRelease()
        L7:
            androidx.compose.ui.layout.LayoutNodeSubcompositionsState r0 = r3.subcompositionsState
            if (r0 == 0) goto Le
            r0.onRelease()
        Le:
            androidx.compose.ui.node.NodeCoordinator r0 = r3.getOuterCoordinator$ui_release()
            androidx.compose.ui.node.NodeCoordinator r1 = r3.getInnerCoordinator$ui_release()
            androidx.compose.ui.node.NodeCoordinator r1 = r1.getWrapped$ui_release()
        L1a:
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r2 != 0) goto L2a
            if (r0 == 0) goto L2a
            r0.onRelease()
            androidx.compose.ui.node.NodeCoordinator r0 = r0.getWrapped$ui_release()
            goto L1a
        L2a:
            return
    }

    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    public void onReuse() {
            r1 = this;
            boolean r0 = r1.isAttached()
            if (r0 != 0) goto Lb
            java.lang.String r0 = "onReuse is only expected on attached node"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalArgumentException(r0)
        Lb:
            androidx.compose.ui.viewinterop.AndroidViewHolder r0 = r1.interopViewFactoryHolder
            if (r0 == 0) goto L12
            r0.onReuse()
        L12:
            androidx.compose.ui.layout.LayoutNodeSubcompositionsState r0 = r1.subcompositionsState
            if (r0 == 0) goto L19
            r0.onReuse()
        L19:
            boolean r0 = r1.isDeactivated()
            if (r0 == 0) goto L26
            r0 = 0
            r1.isDeactivated = r0
            r1.invalidateSemantics$ui_release()
            goto L29
        L26:
            r1.resetModifierState()
        L29:
            int r0 = androidx.compose.ui.semantics.SemanticsModifierKt.generateSemanticsId()
            r1.setSemanticsId(r0)
            androidx.compose.ui.node.NodeChain r0 = r1.nodes
            r0.markAsAttached()
            androidx.compose.ui.node.NodeChain r0 = r1.nodes
            r0.runAttachLifecycle()
            r1.rescheduleRemeasureOrRelayout$ui_release(r1)
            return
    }

    public final void onZSortedChildrenInvalidated$ui_release() {
            r1 = this;
            boolean r0 = r1.isVirtual
            if (r0 == 0) goto Le
            androidx.compose.ui.node.LayoutNode r0 = r1.getParent$ui_release()
            if (r0 == 0) goto L11
            r0.onZSortedChildrenInvalidated$ui_release()
            goto L11
        Le:
            r0 = 1
            r1.zSortedChildrenInvalidated = r0
        L11:
            return
    }

    public final void place$ui_release(int r9, int r10) {
            r8 = this;
            androidx.compose.ui.node.LayoutNode$UsageByParent r0 = r8.intrinsicsUsageByParent
            androidx.compose.ui.node.LayoutNode$UsageByParent r1 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
            if (r0 != r1) goto L9
            r8.clearSubtreePlacementIntrinsicsUsage()
        L9:
            androidx.compose.ui.node.LayoutNode r0 = r8.getParent$ui_release()
            if (r0 == 0) goto L1b
            androidx.compose.ui.node.NodeCoordinator r0 = r0.getInnerCoordinator$ui_release()
            if (r0 == 0) goto L1b
            androidx.compose.ui.layout.Placeable$PlacementScope r0 = r0.getPlacementScope()
            if (r0 != 0) goto L23
        L1b:
            androidx.compose.ui.node.Owner r0 = androidx.compose.ui.node.LayoutNodeKt.requireOwner(r8)
            androidx.compose.ui.layout.Placeable$PlacementScope r0 = r0.getPlacementScope()
        L23:
            r1 = r0
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r0 = r8.getMeasurePassDelegate$ui_release()
            r2 = r0
            androidx.compose.ui.layout.Placeable r2 = (androidx.compose.ui.layout.Placeable) r2
            r6 = 4
            r7 = 0
            r5 = 0
            r3 = r9
            r4 = r10
            androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    /* renamed from: remeasure-_Sx5XlM$ui_release  reason: not valid java name */
    public final boolean m5330remeasure_Sx5XlM$ui_release(androidx.compose.ui.unit.Constraints r4) {
            r3 = this;
            if (r4 == 0) goto L18
            androidx.compose.ui.node.LayoutNode$UsageByParent r0 = r3.intrinsicsUsageByParent
            androidx.compose.ui.node.LayoutNode$UsageByParent r1 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
            if (r0 != r1) goto Lb
            r3.clearSubtreeIntrinsicsUsage$ui_release()
        Lb:
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r0 = r3.getMeasurePassDelegate$ui_release()
            long r1 = r4.m6258unboximpl()
            boolean r4 = r0.m5352remeasureBRTryo0(r1)
            goto L19
        L18:
            r4 = 0
        L19:
            return r4
    }

    public final void removeAll$ui_release() {
            r2 = this;
            androidx.compose.ui.node.MutableVectorWithMutationTracking<androidx.compose.ui.node.LayoutNode> r0 = r2._foldedChildren
            int r0 = r0.getSize()
            int r0 = r0 + (-1)
        L8:
            r1 = -1
            if (r1 >= r0) goto L19
            androidx.compose.ui.node.MutableVectorWithMutationTracking<androidx.compose.ui.node.LayoutNode> r1 = r2._foldedChildren
            java.lang.Object r1 = r1.get(r0)
            androidx.compose.ui.node.LayoutNode r1 = (androidx.compose.ui.node.LayoutNode) r1
            r2.onChildRemoved(r1)
            int r0 = r0 + (-1)
            goto L8
        L19:
            androidx.compose.ui.node.MutableVectorWithMutationTracking<androidx.compose.ui.node.LayoutNode> r0 = r2._foldedChildren
            r0.clear()
            return
    }

    public final void removeAt$ui_release(int r4, int r5) {
            r3 = this;
            r0 = 1
            if (r5 < 0) goto L5
            r1 = r0
            goto L6
        L5:
            r1 = 0
        L6:
            if (r1 != 0) goto L20
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "count ("
            r1.<init>(r2)
            java.lang.StringBuilder r1 = r1.append(r5)
            java.lang.String r2 = ") must be greater than 0"
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalArgumentException(r1)
        L20:
            int r5 = r5 + r4
            int r5 = r5 - r0
            if (r4 > r5) goto L3c
        L24:
            androidx.compose.ui.node.MutableVectorWithMutationTracking<androidx.compose.ui.node.LayoutNode> r0 = r3._foldedChildren
            java.lang.Object r0 = r0.get(r5)
            androidx.compose.ui.node.LayoutNode r0 = (androidx.compose.ui.node.LayoutNode) r0
            r3.onChildRemoved(r0)
            androidx.compose.ui.node.MutableVectorWithMutationTracking<androidx.compose.ui.node.LayoutNode> r0 = r3._foldedChildren
            java.lang.Object r0 = r0.removeAt(r5)
            androidx.compose.ui.node.LayoutNode r0 = (androidx.compose.ui.node.LayoutNode) r0
            if (r5 == r4) goto L3c
            int r5 = r5 + (-1)
            goto L24
        L3c:
            return
    }

    public final void replace$ui_release() {
            r2 = this;
            androidx.compose.ui.node.LayoutNode$UsageByParent r0 = r2.intrinsicsUsageByParent
            androidx.compose.ui.node.LayoutNode$UsageByParent r1 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
            if (r0 != r1) goto L9
            r2.clearSubtreePlacementIntrinsicsUsage()
        L9:
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r0 = r2.getMeasurePassDelegate$ui_release()
            r0.replace()
            return
    }

    public final void requestLookaheadRelayout$ui_release(boolean r3) {
            r2 = this;
            boolean r0 = r2.isVirtual
            if (r0 != 0) goto Lc
            androidx.compose.ui.node.Owner r0 = r2.owner
            if (r0 == 0) goto Lc
            r1 = 1
            r0.onRequestRelayout(r2, r1, r3)
        Lc:
            return
    }

    public final void requestLookaheadRemeasure$ui_release(boolean r4, boolean r5, boolean r6) {
            r3 = this;
            androidx.compose.ui.node.LayoutNode r0 = r3.lookaheadRoot
            r1 = 1
            if (r0 == 0) goto L7
            r0 = r1
            goto L8
        L7:
            r0 = 0
        L8:
            if (r0 != 0) goto Lf
            java.lang.String r0 = "Lookahead measure cannot be requested on a node that is not a part of theLookaheadScope"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        Lf:
            androidx.compose.ui.node.Owner r0 = r3.owner
            if (r0 != 0) goto L14
            return
        L14:
            boolean r2 = r3.ignoreRemeasureRequests
            if (r2 != 0) goto L2b
            boolean r2 = r3.isVirtual
            if (r2 != 0) goto L2b
            r0.onRequestMeasure(r3, r1, r4, r5)
            if (r6 == 0) goto L2b
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r5 = r3.getLookaheadPassDelegate$ui_release()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            r5.invalidateIntrinsicsParent(r4)
        L2b:
            return
    }

    public final void requestRelayout$ui_release(boolean r8) {
            r7 = this;
            boolean r0 = r7.isVirtual
            if (r0 != 0) goto L10
            androidx.compose.ui.node.Owner r1 = r7.owner
            if (r1 == 0) goto L10
            r5 = 2
            r6 = 0
            r3 = 0
            r2 = r7
            r4 = r8
            androidx.compose.ui.node.Owner.onRequestRelayout$default(r1, r2, r3, r4, r5, r6)
        L10:
            return
    }

    public final void requestRemeasure$ui_release(boolean r9, boolean r10, boolean r11) {
            r8 = this;
            boolean r0 = r8.ignoreRemeasureRequests
            if (r0 != 0) goto L1f
            boolean r0 = r8.isVirtual
            if (r0 != 0) goto L1f
            androidx.compose.ui.node.Owner r1 = r8.owner
            if (r1 != 0) goto Ld
            return
        Ld:
            r6 = 2
            r7 = 0
            r3 = 0
            r2 = r8
            r4 = r9
            r5 = r10
            androidx.compose.ui.node.Owner.onRequestMeasure$default(r1, r2, r3, r4, r5, r6, r7)
            if (r11 == 0) goto L1f
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r10 = r8.getMeasurePassDelegate$ui_release()
            r10.invalidateIntrinsicsParent(r9)
        L1f:
            return
    }

    public final void rescheduleRemeasureOrRelayout$ui_release(androidx.compose.ui.node.LayoutNode r9) {
            r8 = this;
            androidx.compose.ui.node.LayoutNode$LayoutState r0 = r9.getLayoutState$ui_release()
            int[] r1 = androidx.compose.ui.node.LayoutNode.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 != r1) goto L42
            boolean r0 = r9.getLookaheadMeasurePending$ui_release()
            if (r0 == 0) goto L1f
            r6 = 6
            r7 = 0
            r3 = 1
            r4 = 0
            r5 = 0
            r2 = r9
            requestLookaheadRemeasure$ui_release$default(r2, r3, r4, r5, r6, r7)
            goto L41
        L1f:
            boolean r0 = r9.getLookaheadLayoutPending$ui_release()
            if (r0 == 0) goto L28
            r9.requestLookaheadRelayout$ui_release(r1)
        L28:
            boolean r0 = r9.getMeasurePending$ui_release()
            if (r0 == 0) goto L38
            r6 = 6
            r7 = 0
            r3 = 1
            r4 = 0
            r5 = 0
            r2 = r9
            requestRemeasure$ui_release$default(r2, r3, r4, r5, r6, r7)
            goto L41
        L38:
            boolean r0 = r9.getLayoutPending$ui_release()
            if (r0 == 0) goto L41
            r9.requestRelayout$ui_release(r1)
        L41:
            return
        L42:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unexpected state "
            r1.<init>(r2)
            androidx.compose.ui.node.LayoutNode$LayoutState r9 = r9.getLayoutState$ui_release()
            java.lang.StringBuilder r9 = r1.append(r9)
            java.lang.String r9 = r9.toString()
            r0.<init>(r9)
            throw r0
    }

    public final void resetSubtreeIntrinsicsUsage$ui_release() {
            r6 = this;
            androidx.compose.runtime.collection.MutableVector r0 = r6.get_children$ui_release()
            int r1 = r0.getSize()
            if (r1 <= 0) goto L22
            java.lang.Object[] r0 = r0.getContent()
            r2 = 0
        Lf:
            r3 = r0[r2]
            androidx.compose.ui.node.LayoutNode r3 = (androidx.compose.ui.node.LayoutNode) r3
            androidx.compose.ui.node.LayoutNode$UsageByParent r4 = r3.previousIntrinsicsUsageByParent
            r3.intrinsicsUsageByParent = r4
            androidx.compose.ui.node.LayoutNode$UsageByParent r5 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
            if (r4 == r5) goto L1e
            r3.resetSubtreeIntrinsicsUsage$ui_release()
        L1e:
            int r2 = r2 + 1
            if (r2 < r1) goto Lf
        L22:
            return
    }

    public final void setCanMultiMeasure$ui_release(boolean r1) {
            r0 = this;
            r0.canMultiMeasure = r1
            return
    }

    @Override // androidx.compose.ui.node.ComposeUiNode
    public void setCompositeKeyHash(int r1) {
            r0 = this;
            r0.compositeKeyHash = r1
            return
    }

    @Override // androidx.compose.ui.node.ComposeUiNode
    public void setCompositionLocalMap(androidx.compose.runtime.CompositionLocalMap r10) {
            r9 = this;
            r9.compositionLocalMap = r10
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            java.lang.Object r0 = r10.get(r0)
            androidx.compose.ui.unit.Density r0 = (androidx.compose.ui.unit.Density) r0
            r9.setDensity(r0)
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            java.lang.Object r0 = r10.get(r0)
            androidx.compose.ui.unit.LayoutDirection r0 = (androidx.compose.ui.unit.LayoutDirection) r0
            r9.setLayoutDirection(r0)
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            java.lang.Object r10 = r10.get(r0)
            androidx.compose.ui.platform.ViewConfiguration r10 = (androidx.compose.ui.platform.ViewConfiguration) r10
            r9.setViewConfiguration(r10)
            androidx.compose.ui.node.NodeChain r10 = r9.nodes
            r0 = 32768(0x8000, float:4.5918E-41)
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            int r1 = androidx.compose.ui.node.NodeChain.access$getAggregateChildKindSet(r10)
            r1 = r1 & r0
            if (r1 == 0) goto Lbe
            androidx.compose.ui.Modifier$Node r10 = r10.getHead$ui_release()
        L43:
            if (r10 == 0) goto Lbe
            int r1 = r10.getKindSet$ui_release()
            r1 = r1 & r0
            if (r1 == 0) goto Lb2
            r1 = 0
            r2 = r10
            r3 = r1
        L4f:
            if (r2 == 0) goto Lb2
            boolean r4 = r2 instanceof androidx.compose.ui.node.CompositionLocalConsumerModifierNode
            r5 = 1
            if (r4 == 0) goto L6a
            androidx.compose.ui.node.CompositionLocalConsumerModifierNode r2 = (androidx.compose.ui.node.CompositionLocalConsumerModifierNode) r2
            androidx.compose.ui.Modifier$Node r2 = r2.getNode()
            boolean r4 = r2.isAttached()
            if (r4 == 0) goto L66
            androidx.compose.ui.node.NodeKindKt.autoInvalidateUpdatedNode(r2)
            goto Lad
        L66:
            r2.setUpdatedNodeAwaitingAttachForInvalidation$ui_release(r5)
            goto Lad
        L6a:
            int r4 = r2.getKindSet$ui_release()
            r4 = r4 & r0
            if (r4 == 0) goto Lad
            boolean r4 = r2 instanceof androidx.compose.ui.node.DelegatingNode
            if (r4 == 0) goto Lad
            r4 = r2
            androidx.compose.ui.node.DelegatingNode r4 = (androidx.compose.ui.node.DelegatingNode) r4
            androidx.compose.ui.Modifier$Node r4 = r4.getDelegate$ui_release()
            r6 = 0
            r7 = r6
        L7e:
            if (r4 == 0) goto Laa
            int r8 = r4.getKindSet$ui_release()
            r8 = r8 & r0
            if (r8 == 0) goto La5
            int r7 = r7 + 1
            if (r7 != r5) goto L8d
            r2 = r4
            goto La5
        L8d:
            if (r3 != 0) goto L98
            androidx.compose.runtime.collection.MutableVector r3 = new androidx.compose.runtime.collection.MutableVector
            r8 = 16
            androidx.compose.ui.Modifier$Node[] r8 = new androidx.compose.ui.Modifier.Node[r8]
            r3.<init>(r8, r6)
        L98:
            if (r2 == 0) goto La0
            if (r3 == 0) goto L9f
            r3.add(r2)
        L9f:
            r2 = r1
        La0:
            if (r3 == 0) goto La5
            r3.add(r4)
        La5:
            androidx.compose.ui.Modifier$Node r4 = r4.getChild$ui_release()
            goto L7e
        Laa:
            if (r7 != r5) goto Lad
            goto L4f
        Lad:
            androidx.compose.ui.Modifier$Node r2 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r3)
            goto L4f
        Lb2:
            int r1 = r10.getAggregateChildKindSet$ui_release()
            r1 = r1 & r0
            if (r1 == 0) goto Lbe
            androidx.compose.ui.Modifier$Node r10 = r10.getChild$ui_release()
            goto L43
        Lbe:
            return
    }

    @Override // androidx.compose.ui.node.ComposeUiNode
    public void setDensity(androidx.compose.ui.unit.Density r3) {
            r2 = this;
            androidx.compose.ui.unit.Density r0 = r2.density
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 != 0) goto L38
            r2.density = r3
            r2.onDensityOrLayoutDirectionChanged()
            androidx.compose.ui.node.NodeChain r3 = r2.nodes
            androidx.compose.ui.Modifier$Node r3 = r3.getHead$ui_release()
        L13:
            if (r3 == 0) goto L38
            r0 = 16
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            int r1 = r3.getKindSet$ui_release()
            r0 = r0 & r1
            if (r0 == 0) goto L29
            r0 = r3
            androidx.compose.ui.node.PointerInputModifierNode r0 = (androidx.compose.ui.node.PointerInputModifierNode) r0
            r0.onDensityChange()
            goto L33
        L29:
            boolean r0 = r3 instanceof androidx.compose.ui.draw.CacheDrawModifierNode
            if (r0 == 0) goto L33
            r0 = r3
            androidx.compose.ui.draw.CacheDrawModifierNode r0 = (androidx.compose.ui.draw.CacheDrawModifierNode) r0
            r0.invalidateDrawCache()
        L33:
            androidx.compose.ui.Modifier$Node r3 = r3.getChild$ui_release()
            goto L13
        L38:
            return
    }

    public final void setDepth$ui_release(int r1) {
            r0 = this;
            r0.depth = r1
            return
    }

    public final void setInnerLayerCoordinatorIsDirty$ui_release(boolean r1) {
            r0 = this;
            r0.innerLayerCoordinatorIsDirty = r1
            return
    }

    public final void setInteropViewFactoryHolder$ui_release(androidx.compose.ui.viewinterop.AndroidViewHolder r1) {
            r0 = this;
            r0.interopViewFactoryHolder = r1
            return
    }

    public final void setIntrinsicsUsageByParent$ui_release(androidx.compose.ui.node.LayoutNode.UsageByParent r1) {
            r0 = this;
            r0.intrinsicsUsageByParent = r1
            return
    }

    @Override // androidx.compose.ui.node.ComposeUiNode
    public void setLayoutDirection(androidx.compose.ui.unit.LayoutDirection r10) {
            r9 = this;
            androidx.compose.ui.unit.LayoutDirection r0 = r9.layoutDirection
            if (r0 == r10) goto L8e
            r9.layoutDirection = r10
            r9.onDensityOrLayoutDirectionChanged()
            androidx.compose.ui.node.NodeChain r10 = r9.nodes
            r0 = 4
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            int r1 = androidx.compose.ui.node.NodeChain.access$getAggregateChildKindSet(r10)
            r1 = r1 & r0
            if (r1 == 0) goto L8e
            androidx.compose.ui.Modifier$Node r10 = r10.getHead$ui_release()
        L1b:
            if (r10 == 0) goto L8e
            int r1 = r10.getKindSet$ui_release()
            r1 = r1 & r0
            if (r1 == 0) goto L82
            r1 = 0
            r2 = r10
            r3 = r1
        L27:
            if (r2 == 0) goto L82
            boolean r4 = r2 instanceof androidx.compose.ui.node.DrawModifierNode
            if (r4 == 0) goto L39
            androidx.compose.ui.node.DrawModifierNode r2 = (androidx.compose.ui.node.DrawModifierNode) r2
            boolean r4 = r2 instanceof androidx.compose.ui.draw.CacheDrawModifierNode
            if (r4 == 0) goto L7d
            androidx.compose.ui.draw.CacheDrawModifierNode r2 = (androidx.compose.ui.draw.CacheDrawModifierNode) r2
            r2.invalidateDrawCache()
            goto L7d
        L39:
            int r4 = r2.getKindSet$ui_release()
            r4 = r4 & r0
            if (r4 == 0) goto L7d
            boolean r4 = r2 instanceof androidx.compose.ui.node.DelegatingNode
            if (r4 == 0) goto L7d
            r4 = r2
            androidx.compose.ui.node.DelegatingNode r4 = (androidx.compose.ui.node.DelegatingNode) r4
            androidx.compose.ui.Modifier$Node r4 = r4.getDelegate$ui_release()
            r5 = 0
            r6 = r5
        L4d:
            r7 = 1
            if (r4 == 0) goto L7a
            int r8 = r4.getKindSet$ui_release()
            r8 = r8 & r0
            if (r8 == 0) goto L75
            int r6 = r6 + 1
            if (r6 != r7) goto L5d
            r2 = r4
            goto L75
        L5d:
            if (r3 != 0) goto L68
            androidx.compose.runtime.collection.MutableVector r3 = new androidx.compose.runtime.collection.MutableVector
            r7 = 16
            androidx.compose.ui.Modifier$Node[] r7 = new androidx.compose.ui.Modifier.Node[r7]
            r3.<init>(r7, r5)
        L68:
            if (r2 == 0) goto L70
            if (r3 == 0) goto L6f
            r3.add(r2)
        L6f:
            r2 = r1
        L70:
            if (r3 == 0) goto L75
            r3.add(r4)
        L75:
            androidx.compose.ui.Modifier$Node r4 = r4.getChild$ui_release()
            goto L4d
        L7a:
            if (r6 != r7) goto L7d
            goto L27
        L7d:
            androidx.compose.ui.Modifier$Node r2 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r3)
            goto L27
        L82:
            int r1 = r10.getAggregateChildKindSet$ui_release()
            r1 = r1 & r0
            if (r1 == 0) goto L8e
            androidx.compose.ui.Modifier$Node r10 = r10.getChild$ui_release()
            goto L1b
        L8e:
            return
    }

    @Override // androidx.compose.ui.node.ComposeUiNode
    public void setMeasurePolicy(androidx.compose.ui.layout.MeasurePolicy r2) {
            r1 = this;
            androidx.compose.ui.layout.MeasurePolicy r0 = r1.measurePolicy
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L18
            r1.measurePolicy = r2
            androidx.compose.ui.node.IntrinsicsPolicy r2 = r1.intrinsicsPolicy
            if (r2 == 0) goto L15
            androidx.compose.ui.layout.MeasurePolicy r0 = r1.getMeasurePolicy()
            r2.updateFrom(r0)
        L15:
            r1.invalidateMeasurements$ui_release()
        L18:
            return
    }

    @Override // androidx.compose.ui.node.ComposeUiNode
    public void setModifier(androidx.compose.ui.Modifier r3) {
            r2 = this;
            boolean r0 = r2.isVirtual
            if (r0 == 0) goto Lf
            androidx.compose.ui.Modifier r0 = r2.getModifier()
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            if (r0 != r1) goto Ld
            goto Lf
        Ld:
            r0 = 0
            goto L10
        Lf:
            r0 = 1
        L10:
            if (r0 != 0) goto L17
            java.lang.String r0 = "Modifiers are not supported on virtual LayoutNodes"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalArgumentException(r0)
        L17:
            boolean r0 = r2.isDeactivated()
            if (r0 == 0) goto L22
            java.lang.String r0 = "modifier is updated when deactivated"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalArgumentException(r0)
        L22:
            boolean r0 = r2.isAttached()
            if (r0 == 0) goto L2c
            r2.applyModifier(r3)
            goto L2e
        L2c:
            r2.pendingModifier = r3
        L2e:
            return
    }

    public final void setNeedsOnPositionedDispatch$ui_release(boolean r1) {
            r0 = this;
            r0.needsOnPositionedDispatch = r1
            return
    }

    public final void setOnAttach$ui_release(kotlin.jvm.functions.Function1<? super androidx.compose.ui.node.Owner, kotlin.Unit> r1) {
            r0 = this;
            r0.onAttach = r1
            return
    }

    public final void setOnDetach$ui_release(kotlin.jvm.functions.Function1<? super androidx.compose.ui.node.Owner, kotlin.Unit> r1) {
            r0 = this;
            r0.onDetach = r1
            return
    }

    public void setSemanticsId(int r1) {
            r0 = this;
            r0.semanticsId = r1
            return
    }

    public final void setSubcompositionsState$ui_release(androidx.compose.ui.layout.LayoutNodeSubcompositionsState r1) {
            r0 = this;
            r0.subcompositionsState = r1
            return
    }

    @Override // androidx.compose.ui.node.ComposeUiNode
    public void setViewConfiguration(androidx.compose.ui.platform.ViewConfiguration r11) {
            r10 = this;
            androidx.compose.ui.platform.ViewConfiguration r0 = r10.viewConfiguration
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r11)
            if (r0 != 0) goto L88
            r10.viewConfiguration = r11
            androidx.compose.ui.node.NodeChain r11 = r10.nodes
            r0 = 16
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            int r2 = androidx.compose.ui.node.NodeChain.access$getAggregateChildKindSet(r11)
            r2 = r2 & r1
            if (r2 == 0) goto L88
            androidx.compose.ui.Modifier$Node r11 = r11.getHead$ui_release()
        L1d:
            if (r11 == 0) goto L88
            int r2 = r11.getKindSet$ui_release()
            r2 = r2 & r1
            if (r2 == 0) goto L7c
            r2 = 0
            r3 = r11
            r4 = r2
        L29:
            if (r3 == 0) goto L7c
            boolean r5 = r3 instanceof androidx.compose.ui.node.PointerInputModifierNode
            if (r5 == 0) goto L35
            androidx.compose.ui.node.PointerInputModifierNode r3 = (androidx.compose.ui.node.PointerInputModifierNode) r3
            r3.onViewConfigurationChange()
            goto L77
        L35:
            int r5 = r3.getKindSet$ui_release()
            r5 = r5 & r1
            if (r5 == 0) goto L77
            boolean r5 = r3 instanceof androidx.compose.ui.node.DelegatingNode
            if (r5 == 0) goto L77
            r5 = r3
            androidx.compose.ui.node.DelegatingNode r5 = (androidx.compose.ui.node.DelegatingNode) r5
            androidx.compose.ui.Modifier$Node r5 = r5.getDelegate$ui_release()
            r6 = 0
            r7 = r6
        L49:
            r8 = 1
            if (r5 == 0) goto L74
            int r9 = r5.getKindSet$ui_release()
            r9 = r9 & r1
            if (r9 == 0) goto L6f
            int r7 = r7 + 1
            if (r7 != r8) goto L59
            r3 = r5
            goto L6f
        L59:
            if (r4 != 0) goto L62
            androidx.compose.runtime.collection.MutableVector r4 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r8 = new androidx.compose.ui.Modifier.Node[r0]
            r4.<init>(r8, r6)
        L62:
            if (r3 == 0) goto L6a
            if (r4 == 0) goto L69
            r4.add(r3)
        L69:
            r3 = r2
        L6a:
            if (r4 == 0) goto L6f
            r4.add(r5)
        L6f:
            androidx.compose.ui.Modifier$Node r5 = r5.getChild$ui_release()
            goto L49
        L74:
            if (r7 != r8) goto L77
            goto L29
        L77:
            androidx.compose.ui.Modifier$Node r3 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r4)
            goto L29
        L7c:
            int r2 = r11.getAggregateChildKindSet$ui_release()
            r2 = r2 & r1
            if (r2 == 0) goto L88
            androidx.compose.ui.Modifier$Node r11 = r11.getChild$ui_release()
            goto L1d
        L88:
            return
    }

    public final void setVirtualLookaheadRoot$ui_release(boolean r1) {
            r0 = this;
            r0.isVirtualLookaheadRoot = r1
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
            java.lang.String r1 = androidx.compose.ui.platform.JvmActuals_jvmKt.simpleIdentityToString(r2, r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = " children: "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.util.List r1 = r2.getChildren$ui_release()
            int r1 = r1.size()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = " measurePolicy: "
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.layout.MeasurePolicy r1 = r2.getMeasurePolicy()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    public final void updateChildrenIfDirty$ui_release() {
            r1 = this;
            int r0 = r1.virtualChildrenCount
            if (r0 <= 0) goto L7
            r1.recreateUnfoldedChildrenIfDirty()
        L7:
            return
    }
}
