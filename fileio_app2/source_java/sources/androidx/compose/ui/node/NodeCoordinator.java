package androidx.compose.ui.node;
/* compiled from: NodeCoordinator.kt */
@kotlin.Metadata(d1 = {"\u0000 \u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b&\b \u0018\u0000 ®\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0004®\u0002¯\u0002B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J$\u0010\u0095\u0001\u001a\u00020\u001e2\u0007\u0010\u0096\u0001\u001a\u00020\u00002\u0007\u0010\u0097\u0001\u001a\u00020\u000b2\u0007\u0010\u0098\u0001\u001a\u00020%H\u0002J2\u0010\u0095\u0001\u001a\u00030\u0099\u00012\u0007\u0010\u0096\u0001\u001a\u00020\u00002\b\u0010\u009a\u0001\u001a\u00030\u0099\u00012\u0007\u0010\u009b\u0001\u001a\u00020%H\u0002ø\u0001\u0000¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u001d\u0010\u009e\u0001\u001a\u00020`2\u0006\u0010_\u001a\u00020`H\u0004ø\u0001\u0000¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J'\u0010¡\u0001\u001a\u00020\u00172\b\u0010¢\u0001\u001a\u00030\u0099\u00012\u0006\u0010_\u001a\u00020`H\u0004ø\u0001\u0000¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u001b\u0010¥\u0001\u001a\u00020\u001e2\u0007\u0010¦\u0001\u001a\u00020\u001c2\t\u0010§\u0001\u001a\u0004\u0018\u00010\u001dJ\u001c\u0010¨\u0001\u001a\u00020\u001e2\u0007\u0010¦\u0001\u001a\u00020\u001c2\b\u0010©\u0001\u001a\u00030ª\u0001H\u0004J\u001d\u0010«\u0001\u001a\u00020\u001e2\u0007\u0010¦\u0001\u001a\u00020\u001c2\t\u0010§\u0001\u001a\u0004\u0018\u00010\u001dH\u0002J\t\u0010¬\u0001\u001a\u00020\u001eH&J\u0018\u0010\u00ad\u0001\u001a\u00020\u00002\u0007\u0010®\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0003\b¯\u0001J*\u0010°\u0001\u001a\u00030\u0099\u00012\u0007\u0010q\u001a\u00030\u0099\u00012\t\b\u0002\u0010\u009b\u0001\u001a\u00020%H\u0016ø\u0001\u0000¢\u0006\u0006\b±\u0001\u0010²\u0001J\u001b\u0010³\u0001\u001a\u00020\u001e2\u0007\u0010´\u0001\u001a\u00020\u000b2\u0007\u0010\u0098\u0001\u001a\u00020%H\u0002J#\u0010µ\u0001\u001a\u00020%2\f\u0010¶\u0001\u001a\u0007\u0012\u0002\b\u00030·\u0001H\u0002ø\u0001\u0000¢\u0006\u0006\b¸\u0001\u0010¹\u0001J$\u0010º\u0001\u001a\u0005\u0018\u00010\u0086\u00012\f\u0010¶\u0001\u001a\u0007\u0012\u0002\b\u00030·\u0001ø\u0001\u0000¢\u0006\u0006\b»\u0001\u0010¼\u0001J\u0015\u0010½\u0001\u001a\u0005\u0018\u00010\u0086\u00012\u0007\u0010¾\u0001\u001a\u00020%H\u0002JC\u0010¿\u0001\u001a\u00020\u001e2\b\u0010À\u0001\u001a\u00030Á\u00012\b\u0010¢\u0001\u001a\u00030\u0099\u00012\b\u0010Â\u0001\u001a\u00030Ã\u00012\u0007\u0010Ä\u0001\u001a\u00020%2\u0007\u0010Å\u0001\u001a\u00020%ø\u0001\u0000¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001JE\u0010È\u0001\u001a\u00020\u001e2\b\u0010À\u0001\u001a\u00030Á\u00012\b\u0010¢\u0001\u001a\u00030\u0099\u00012\b\u0010Â\u0001\u001a\u00030Ã\u00012\u0007\u0010Ä\u0001\u001a\u00020%2\u0007\u0010Å\u0001\u001a\u00020%H\u0016ø\u0001\u0000¢\u0006\u0006\bÉ\u0001\u0010Ç\u0001J\t\u0010Ê\u0001\u001a\u00020\u001eH\u0016J\u001f\u0010Ë\u0001\u001a\u00020%2\b\u0010¢\u0001\u001a\u00030\u0099\u0001H\u0004ø\u0001\u0000¢\u0006\u0006\bÌ\u0001\u0010Í\u0001J\u0007\u0010Î\u0001\u001a\u00020%J\u001c\u0010Ï\u0001\u001a\u00030Ð\u00012\u0007\u0010Ñ\u0001\u001a\u00020\u00032\u0007\u0010\u0098\u0001\u001a\u00020%H\u0016J)\u0010Ò\u0001\u001a\u00030\u0099\u00012\u0007\u0010Ñ\u0001\u001a\u00020\u00032\b\u0010Ó\u0001\u001a\u00030\u0099\u0001H\u0016ø\u0001\u0000¢\u0006\u0006\bÔ\u0001\u0010Õ\u0001J2\u0010Ò\u0001\u001a\u00030\u0099\u00012\u0007\u0010Ñ\u0001\u001a\u00020\u00032\b\u0010Ó\u0001\u001a\u00030\u0099\u00012\u0007\u0010\u009b\u0001\u001a\u00020%H\u0016ø\u0001\u0000¢\u0006\u0006\bÖ\u0001\u0010×\u0001J \u0010Ø\u0001\u001a\u00030\u0099\u00012\b\u0010Ù\u0001\u001a\u00030\u0099\u0001H\u0016ø\u0001\u0000¢\u0006\u0006\bÚ\u0001\u0010 \u0001J \u0010Û\u0001\u001a\u00030\u0099\u00012\b\u0010Ù\u0001\u001a\u00030\u0099\u0001H\u0016ø\u0001\u0000¢\u0006\u0006\bÜ\u0001\u0010 \u0001J \u0010Ý\u0001\u001a\u00030\u0099\u00012\b\u0010Ù\u0001\u001a\u00030\u0099\u0001H\u0016ø\u0001\u0000¢\u0006\u0006\bÞ\u0001\u0010 \u0001J \u0010ß\u0001\u001a\u00030\u0099\u00012\b\u0010¢\u0001\u001a\u00030\u0099\u0001H\u0002ø\u0001\u0000¢\u0006\u0006\bà\u0001\u0010 \u0001J\u000f\u0010á\u0001\u001a\u00020\u001eH\u0000¢\u0006\u0003\bâ\u0001J\t\u0010ã\u0001\u001a\u00020\u001eH\u0016J\u0007\u0010ä\u0001\u001a\u00020\u001eJ\u001b\u0010å\u0001\u001a\u00020\u001e2\u0007\u0010æ\u0001\u001a\u00020e2\u0007\u0010ç\u0001\u001a\u00020eH\u0014J\u0007\u0010è\u0001\u001a\u00020\u001eJ\u0007\u0010é\u0001\u001a\u00020\u001eJ\u0007\u0010ê\u0001\u001a\u00020\u001eJ\u001d\u0010ë\u0001\u001a\u00020\u001e2\u0007\u0010¦\u0001\u001a\u00020\u001c2\t\u0010§\u0001\u001a\u0004\u0018\u00010\u001dH\u0016J2\u0010ì\u0001\u001a\u00030í\u00012\u0007\u0010î\u0001\u001a\u00020;2\u0010\b\u0004\u0010ï\u0001\u001a\t\u0012\u0005\u0012\u00030í\u000102H\u0084\bø\u0001\u0000¢\u0006\u0006\bð\u0001\u0010ñ\u0001JA\u0010ò\u0001\u001a\u00020\u001e2\u0006\u0010q\u001a\u00020p2\u0007\u0010\u0091\u0001\u001a\u00020\u00172\u0019\u0010E\u001a\u0015\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\u001e\u0018\u00010B¢\u0006\u0002\bDH\u0014ø\u0001\u0000¢\u0006\u0006\bó\u0001\u0010ô\u0001J.\u0010ò\u0001\u001a\u00020\u001e2\u0006\u0010q\u001a\u00020p2\u0007\u0010\u0091\u0001\u001a\u00020\u00172\u0006\u0010?\u001a\u00020\u001dH\u0014ø\u0001\u0000¢\u0006\u0006\bó\u0001\u0010õ\u0001JK\u0010ö\u0001\u001a\u00020\u001e2\u0006\u0010q\u001a\u00020p2\u0007\u0010\u0091\u0001\u001a\u00020\u00172\u0019\u0010E\u001a\u0015\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\u001e\u0018\u00010B¢\u0006\u0002\bD2\b\u0010!\u001a\u0004\u0018\u00010\u001dH\u0002ø\u0001\u0000¢\u0006\u0006\b÷\u0001\u0010ø\u0001JI\u0010ù\u0001\u001a\u00020\u001e2\u0006\u0010q\u001a\u00020p2\u0007\u0010\u0091\u0001\u001a\u00020\u00172\u0019\u0010E\u001a\u0015\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\u001e\u0018\u00010B¢\u0006\u0002\bD2\b\u0010?\u001a\u0004\u0018\u00010\u001dø\u0001\u0000¢\u0006\u0006\bú\u0001\u0010ø\u0001J,\u0010û\u0001\u001a\u00020\u001e2\u0007\u0010´\u0001\u001a\u00020\u000b2\u0007\u0010\u0098\u0001\u001a\u00020%2\t\b\u0002\u0010ü\u0001\u001a\u00020%H\u0000¢\u0006\u0003\bý\u0001J\u0007\u0010þ\u0001\u001a\u00020\u001eJ\u000f\u0010ÿ\u0001\u001a\u00020\u001eH\u0010¢\u0006\u0003\b\u0080\u0002J \u0010\u0081\u0002\u001a\u00030\u0099\u00012\b\u0010\u0082\u0002\u001a\u00030\u0099\u0001H\u0016ø\u0001\u0000¢\u0006\u0006\b\u0083\u0002\u0010 \u0001J\u0007\u0010\u0084\u0002\u001a\u00020%J*\u0010\u0085\u0002\u001a\u00030\u0099\u00012\u0007\u0010q\u001a\u00030\u0099\u00012\t\b\u0002\u0010\u009b\u0001\u001a\u00020%H\u0016ø\u0001\u0000¢\u0006\u0006\b\u0086\u0002\u0010²\u0001J\b\u0010\u0087\u0002\u001a\u00030Ð\u0001J(\u0010\u0088\u0002\u001a\u00020\u001e2\u0007\u0010Ñ\u0001\u001a\u00020\u00032\b\u0010\u0089\u0002\u001a\u00030\u008a\u0002H\u0016ø\u0001\u0000¢\u0006\u0006\b\u008b\u0002\u0010\u008c\u0002J(\u0010\u008d\u0002\u001a\u00020\u001e2\u0007\u0010\u0096\u0001\u001a\u00020\u00002\b\u0010\u0089\u0002\u001a\u00030\u008a\u0002H\u0002ø\u0001\u0000¢\u0006\u0006\b\u008e\u0002\u0010\u008f\u0002J(\u0010\u0090\u0002\u001a\u00020\u001e2\u0007\u0010\u0096\u0001\u001a\u00020\u00002\b\u0010\u0089\u0002\u001a\u00030\u008a\u0002H\u0002ø\u0001\u0000¢\u0006\u0006\b\u0091\u0002\u0010\u008f\u0002J\u001f\u0010\u0092\u0002\u001a\u00020\u001e2\b\u0010\u0089\u0002\u001a\u00030\u008a\u0002H\u0016ø\u0001\u0000¢\u0006\u0006\b\u0093\u0002\u0010\u0094\u0002J-\u0010\u0095\u0002\u001a\u00020\u001e2\u0019\u0010E\u001a\u0015\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\u001e\u0018\u00010B¢\u0006\u0002\bD2\t\b\u0002\u0010\u0096\u0002\u001a\u00020%J\u0014\u0010\u0097\u0002\u001a\u00020\u001e2\t\b\u0002\u0010\u0098\u0002\u001a\u00020%H\u0002JF\u0010\u0099\u0002\u001a\u00020\u001e\"\u0007\b\u0000\u0010\u009a\u0002\u0018\u00012\u000f\u0010¶\u0001\u001a\n\u0012\u0005\u0012\u0003H\u009a\u00020·\u00012\u0014\u0010ï\u0001\u001a\u000f\u0012\u0005\u0012\u0003H\u009a\u0002\u0012\u0004\u0012\u00020\u001e0BH\u0086\bø\u0001\u0000¢\u0006\u0006\b\u009b\u0002\u0010\u009c\u0002J2\u0010\u0099\u0002\u001a\u00020\u001e2\u0007\u0010\u009d\u0002\u001a\u00020e2\u0007\u0010¾\u0001\u001a\u00020%2\u0014\u0010ï\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u0086\u0001\u0012\u0004\u0012\u00020\u001e0BH\u0086\bJ \u0010\u009e\u0002\u001a\u00030\u0099\u00012\b\u0010\u009f\u0002\u001a\u00030\u0099\u0001H\u0016ø\u0001\u0000¢\u0006\u0006\b \u0002\u0010 \u0001J(\u0010¡\u0002\u001a\u00020\u001e2\u0007\u0010¦\u0001\u001a\u00020\u001c2\u0013\u0010ï\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001e0BH\u0084\bJ\u001f\u0010¢\u0002\u001a\u00020%2\b\u0010¢\u0001\u001a\u00030\u0099\u0001H\u0004ø\u0001\u0000¢\u0006\u0006\b£\u0002\u0010Í\u0001JL\u0010¤\u0002\u001a\u00020\u001e*\u0005\u0018\u00010\u0086\u00012\b\u0010À\u0001\u001a\u00030Á\u00012\b\u0010¢\u0001\u001a\u00030\u0099\u00012\b\u0010Â\u0001\u001a\u00030Ã\u00012\u0007\u0010Ä\u0001\u001a\u00020%2\u0007\u0010Å\u0001\u001a\u00020%H\u0002ø\u0001\u0000¢\u0006\u0006\b¥\u0002\u0010¦\u0002JU\u0010§\u0002\u001a\u00020\u001e*\u0005\u0018\u00010\u0086\u00012\b\u0010À\u0001\u001a\u00030Á\u00012\b\u0010¢\u0001\u001a\u00030\u0099\u00012\b\u0010Â\u0001\u001a\u00030Ã\u00012\u0007\u0010Ä\u0001\u001a\u00020%2\u0007\u0010Å\u0001\u001a\u00020%2\u0007\u0010¨\u0002\u001a\u00020\u0017H\u0002ø\u0001\u0000¢\u0006\u0006\b©\u0002\u0010ª\u0002JU\u0010«\u0002\u001a\u00020\u001e*\u0005\u0018\u00010\u0086\u00012\b\u0010À\u0001\u001a\u00030Á\u00012\b\u0010¢\u0001\u001a\u00030\u0099\u00012\b\u0010Â\u0001\u001a\u00030Ã\u00012\u0007\u0010Ä\u0001\u001a\u00020%2\u0007\u0010Å\u0001\u001a\u00020%2\u0007\u0010¨\u0002\u001a\u00020\u0017H\u0002ø\u0001\u0000¢\u0006\u0006\b¬\u0002\u0010ª\u0002J\r\u0010\u00ad\u0002\u001a\u00020\u0000*\u00020\u0003H\u0002R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R(\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0012\u0004\u0012\u00020\u001e0\u001bX\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u001f\u0010 R\u0010\u0010!\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\"\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u0019R\u001a\u0010$\u001a\u00020%X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010*\u001a\u00020%X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010'\"\u0004\b,\u0010)R\u0014\u0010-\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010'R\u0014\u0010/\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010'R\u0014\u00101\u001a\b\u0012\u0004\u0012\u00020\u001e02X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00103\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u0010'R\u000e\u00104\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00105\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u0010'R\u000e\u00106\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u00108\u001a\u00020%2\u0006\u00107\u001a\u00020%@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b9\u0010'R\u001a\u0010:\u001a\u00020;8@X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b<\u0010=R\"\u0010?\u001a\u0004\u0018\u00010>2\b\u00107\u001a\u0004\u0018\u00010>@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b@\u0010ARD\u0010E\u001a\u0015\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\u001e\u0018\u00010B¢\u0006\u0002\bD2\u0019\u00107\u001a\u0015\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\u001e\u0018\u00010B¢\u0006\u0002\bD@BX\u0084\u000e¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u000e\u0010H\u001a\u00020IX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020KX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010L\u001a\u0004\u0018\u00010MX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010N\u001a\u00020K8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bO\u0010PR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010RR&\u0010T\u001a\u0004\u0018\u00010S2\b\u00107\u001a\u0004\u0018\u00010S@dX¦\u000e¢\u0006\f\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR$\u0010Z\u001a\u00020\t2\u0006\u0010Y\u001a\u00020\t8P@PX\u0090\u000e¢\u0006\f\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u0017\u0010_\u001a\u00020`8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\ba\u0010=R\u001c\u0010b\u001a\u0010\u0012\u0004\u0012\u00020d\u0012\u0004\u0012\u00020e\u0018\u00010cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010f\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bg\u0010\u0012R\u0013\u0010h\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\bi\u0010\u0015R\u0016\u0010j\u001a\u0004\u0018\u00010k8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bl\u0010mR\u0013\u0010n\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\bo\u0010\u0015R,\u0010q\u001a\u00020p2\u0006\u00107\u001a\u00020p@TX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010u\u001a\u0004\br\u0010=\"\u0004\bs\u0010tR\u001a\u0010v\u001a\b\u0012\u0004\u0012\u00020d0w8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bx\u0010yR\u0014\u0010z\u001a\u00020\u000b8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b{\u0010|R\u000e\u0010}\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010~\u001a\u00020\u007f8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0007\u001a\u0005\b\u0080\u0001\u0010=R\u0018\u0010\u0081\u0001\u001a\u00030\u0082\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0016\u0010\u0085\u0001\u001a\u00030\u0086\u0001X¦\u0004¢\u0006\b\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R!\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u0000X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R!\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u0000X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u008f\u0001\u0010\u008b\u0001\"\u0006\b\u0090\u0001\u0010\u008d\u0001R(\u0010\u0091\u0001\u001a\u00020\u00172\u0006\u00107\u001a\u00020\u0017@DX\u0086\u000e¢\u0006\u0011\n\u0000\u001a\u0005\b\u0092\u0001\u0010\u0019\"\u0006\b\u0093\u0001\u0010\u0094\u0001\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006°\u0002"}, d2 = {"Landroidx/compose/ui/node/NodeCoordinator;", "Landroidx/compose/ui/node/LookaheadCapablePlaceable;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "Landroidx/compose/ui/node/OwnerScope;", "layoutNode", "Landroidx/compose/ui/node/LayoutNode;", "(Landroidx/compose/ui/node/LayoutNode;)V", "_measureResult", "Landroidx/compose/ui/layout/MeasureResult;", "_rectCache", "Landroidx/compose/ui/geometry/MutableRect;", "alignmentLinesOwner", "Landroidx/compose/ui/node/AlignmentLinesOwner;", "getAlignmentLinesOwner", "()Landroidx/compose/ui/node/AlignmentLinesOwner;", "child", "getChild", "()Landroidx/compose/ui/node/LookaheadCapablePlaceable;", "coordinates", "getCoordinates", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "density", "", "getDensity", "()F", "drawBlock", "Lkotlin/Function2;", "Landroidx/compose/ui/graphics/Canvas;", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "", "getDrawBlock$annotations", "()V", "explicitLayer", "fontScale", "getFontScale", "forceMeasureWithLookaheadConstraints", "", "getForceMeasureWithLookaheadConstraints$ui_release", "()Z", "setForceMeasureWithLookaheadConstraints$ui_release", "(Z)V", "forcePlaceWithLookaheadOffset", "getForcePlaceWithLookaheadOffset$ui_release", "setForcePlaceWithLookaheadOffset$ui_release", "hasMeasureResult", "getHasMeasureResult", "introducesMotionFrameOfReference", "getIntroducesMotionFrameOfReference", "invalidateParentLayer", "Lkotlin/Function0;", "isAttached", "isClipping", "isValidOwnerScope", "lastLayerAlpha", "<set-?>", "lastLayerDrawingWasSkipped", "getLastLayerDrawingWasSkipped$ui_release", "lastMeasurementConstraints", "Landroidx/compose/ui/unit/Constraints;", "getLastMeasurementConstraints-msEJaDk$ui_release", "()J", "Landroidx/compose/ui/node/OwnedLayer;", "layer", "getLayer", "()Landroidx/compose/ui/node/OwnedLayer;", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "Lkotlin/ExtensionFunctionType;", "layerBlock", "getLayerBlock", "()Lkotlin/jvm/functions/Function1;", "layerDensity", "Landroidx/compose/ui/unit/Density;", "layerLayoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "layerPositionalProperties", "Landroidx/compose/ui/node/LayerPositionalProperties;", "layoutDirection", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutNode", "()Landroidx/compose/ui/node/LayoutNode;", "Landroidx/compose/ui/node/LookaheadDelegate;", "lookaheadDelegate", "getLookaheadDelegate", "()Landroidx/compose/ui/node/LookaheadDelegate;", "setLookaheadDelegate", "(Landroidx/compose/ui/node/LookaheadDelegate;)V", "value", "measureResult", "getMeasureResult$ui_release", "()Landroidx/compose/ui/layout/MeasureResult;", "setMeasureResult$ui_release", "(Landroidx/compose/ui/layout/MeasureResult;)V", "minimumTouchTargetSize", "Landroidx/compose/ui/geometry/Size;", "getMinimumTouchTargetSize-NH-jbRc", "oldAlignmentLines", "", "Landroidx/compose/ui/layout/AlignmentLine;", "", "parent", "getParent", "parentCoordinates", "getParentCoordinates", "parentData", "", "getParentData", "()Ljava/lang/Object;", "parentLayoutCoordinates", "getParentLayoutCoordinates", "Landroidx/compose/ui/unit/IntOffset;", "position", "getPosition-nOcc-ac", "setPosition--gyyYBs", "(J)V", "J", "providedAlignmentLines", "", "getProvidedAlignmentLines", "()Ljava/util/Set;", "rectCache", "getRectCache", "()Landroidx/compose/ui/geometry/MutableRect;", "released", "size", "Landroidx/compose/ui/unit/IntSize;", "getSize-YbymL2g", "snapshotObserver", "Landroidx/compose/ui/node/OwnerSnapshotObserver;", "getSnapshotObserver", "()Landroidx/compose/ui/node/OwnerSnapshotObserver;", "tail", "Landroidx/compose/ui/Modifier$Node;", "getTail", "()Landroidx/compose/ui/Modifier$Node;", "wrapped", "getWrapped$ui_release", "()Landroidx/compose/ui/node/NodeCoordinator;", "setWrapped$ui_release", "(Landroidx/compose/ui/node/NodeCoordinator;)V", "wrappedBy", "getWrappedBy$ui_release", "setWrappedBy$ui_release", "zIndex", "getZIndex", "setZIndex", "(F)V", "ancestorToLocal", "ancestor", "rect", "clipBounds", "Landroidx/compose/ui/geometry/Offset;", "offset", "includeMotionFrameOfReference", "ancestorToLocal-S_NoaFU", "(Landroidx/compose/ui/node/NodeCoordinator;JZ)J", "calculateMinimumTouchTargetPadding", "calculateMinimumTouchTargetPadding-E7KxVPU", "(J)J", "distanceInMinimumTouchTarget", "pointerPosition", "distanceInMinimumTouchTarget-tz77jQw", "(JJ)F", "draw", "canvas", "graphicsLayer", "drawBorder", "paint", "Landroidx/compose/ui/graphics/Paint;", "drawContainedDrawModifiers", "ensureLookaheadDelegateCreated", "findCommonAncestor", "other", "findCommonAncestor$ui_release", "fromParentPosition", "fromParentPosition-8S9VItk", "(JZ)J", "fromParentRect", "bounds", "hasNode", "type", "Landroidx/compose/ui/node/NodeKind;", "hasNode-H91voCI", "(I)Z", "head", "head-H91voCI", "(I)Landroidx/compose/ui/Modifier$Node;", "headNode", "includeTail", "hitTest", "hitTestSource", "Landroidx/compose/ui/node/NodeCoordinator$HitTestSource;", "hitTestResult", "Landroidx/compose/ui/node/HitTestResult;", "isTouchEvent", "isInLayer", "hitTest-YqVAtuI", "(Landroidx/compose/ui/node/NodeCoordinator$HitTestSource;JLandroidx/compose/ui/node/HitTestResult;ZZ)V", "hitTestChild", "hitTestChild-YqVAtuI", "invalidateLayer", "isPointerInBounds", "isPointerInBounds-k-4lQ0M", "(J)Z", "isTransparent", "localBoundingBoxOf", "Landroidx/compose/ui/geometry/Rect;", "sourceCoordinates", "localPositionOf", "relativeToSource", "localPositionOf-R5De75A", "(Landroidx/compose/ui/layout/LayoutCoordinates;J)J", "localPositionOf-S_NoaFU", "(Landroidx/compose/ui/layout/LayoutCoordinates;JZ)J", "localToRoot", "relativeToLocal", "localToRoot-MK-Hz9U", "localToScreen", "localToScreen-MK-Hz9U", "localToWindow", "localToWindow-MK-Hz9U", "offsetFromEdge", "offsetFromEdge-MK-Hz9U", "onCoordinatesUsed", "onCoordinatesUsed$ui_release", "onLayoutModifierNodeChanged", "onLayoutNodeAttach", "onMeasureResultChanged", "width", "height", "onMeasured", "onPlaced", "onRelease", "performDraw", "performingMeasure", "Landroidx/compose/ui/layout/Placeable;", "constraints", "block", "performingMeasure-K40F9xA", "(JLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/layout/Placeable;", "placeAt", "placeAt-f8xVGno", "(JFLkotlin/jvm/functions/Function1;)V", "(JFLandroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "placeSelf", "placeSelf-MLgxB_4", "(JFLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "placeSelfApparentToRealOffset", "placeSelfApparentToRealOffset-MLgxB_4", "rectInParent", "clipToMinimumTouchTargetSize", "rectInParent$ui_release", "releaseLayer", "replace", "replace$ui_release", "screenToLocal", "relativeToScreen", "screenToLocal-MK-Hz9U", "shouldSharePointerInputWithSiblings", "toParentPosition", "toParentPosition-8S9VItk", "touchBoundsInRoot", "transformFrom", "matrix", "Landroidx/compose/ui/graphics/Matrix;", "transformFrom-EL8BTi8", "(Landroidx/compose/ui/layout/LayoutCoordinates;[F)V", "transformFromAncestor", "transformFromAncestor-EL8BTi8", "(Landroidx/compose/ui/node/NodeCoordinator;[F)V", "transformToAncestor", "transformToAncestor-EL8BTi8", "transformToScreen", "transformToScreen-58bKbWc", "([F)V", "updateLayerBlock", "forceUpdateLayerParameters", "updateLayerParameters", "invokeOnLayoutChange", "visitNodes", "T", "visitNodes-aLcG6gQ", "(ILkotlin/jvm/functions/Function1;)V", "mask", "windowToLocal", "relativeToWindow", "windowToLocal-MK-Hz9U", "withPositionTranslation", "withinLayerBounds", "withinLayerBounds-k-4lQ0M", "hit", "hit-1hIXUjU", "(Landroidx/compose/ui/Modifier$Node;Landroidx/compose/ui/node/NodeCoordinator$HitTestSource;JLandroidx/compose/ui/node/HitTestResult;ZZ)V", "hitNear", "distanceFromEdge", "hitNear-JHbHoSQ", "(Landroidx/compose/ui/Modifier$Node;Landroidx/compose/ui/node/NodeCoordinator$HitTestSource;JLandroidx/compose/ui/node/HitTestResult;ZZF)V", "speculativeHit", "speculativeHit-JHbHoSQ", "toCoordinator", "Companion", "HitTestSource", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class NodeCoordinator extends androidx.compose.ui.node.LookaheadCapablePlaceable implements androidx.compose.ui.layout.Measurable, androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.node.OwnerScope {
    public static final int $stable = 0;
    public static final androidx.compose.ui.node.NodeCoordinator.Companion Companion = null;
    public static final java.lang.String ExpectAttachedLayoutCoordinates = "LayoutCoordinate operations are only valid when isAttached is true";
    private static final androidx.compose.ui.node.NodeCoordinator.HitTestSource PointerInputSource = null;
    private static final androidx.compose.ui.node.NodeCoordinator.HitTestSource SemanticsSource = null;
    public static final java.lang.String UnmeasuredError = "Asking for measurement result of unmeasured layout modifier";
    private static final androidx.compose.ui.graphics.ReusableGraphicsLayerScope graphicsLayerScope = null;
    private static final kotlin.jvm.functions.Function1<androidx.compose.ui.node.NodeCoordinator, kotlin.Unit> onCommitAffectingLayer = null;
    private static final kotlin.jvm.functions.Function1<androidx.compose.ui.node.NodeCoordinator, kotlin.Unit> onCommitAffectingLayerParams = null;
    private static final androidx.compose.ui.node.LayerPositionalProperties tmpLayerPositionalProperties = null;
    private static final float[] tmpMatrix = null;
    private androidx.compose.ui.layout.MeasureResult _measureResult;
    private androidx.compose.ui.geometry.MutableRect _rectCache;
    private final kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.Canvas, androidx.compose.ui.graphics.layer.GraphicsLayer, kotlin.Unit> drawBlock;
    private androidx.compose.ui.graphics.layer.GraphicsLayer explicitLayer;
    private boolean forceMeasureWithLookaheadConstraints;
    private boolean forcePlaceWithLookaheadOffset;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> invalidateParentLayer;
    private boolean isClipping;
    private float lastLayerAlpha;
    private boolean lastLayerDrawingWasSkipped;
    private androidx.compose.ui.node.OwnedLayer layer;
    private kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> layerBlock;
    private androidx.compose.ui.unit.Density layerDensity;
    private androidx.compose.ui.unit.LayoutDirection layerLayoutDirection;
    private androidx.compose.ui.node.LayerPositionalProperties layerPositionalProperties;
    private final androidx.compose.ui.node.LayoutNode layoutNode;
    private java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> oldAlignmentLines;
    private long position;
    private boolean released;
    private androidx.compose.ui.node.NodeCoordinator wrapped;
    private androidx.compose.ui.node.NodeCoordinator wrappedBy;
    private float zIndex;

    /* compiled from: NodeCoordinator.kt */
    @kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\u00020\u0016X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0017\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/node/NodeCoordinator$Companion;", "", "()V", "ExpectAttachedLayoutCoordinates", "", "PointerInputSource", "Landroidx/compose/ui/node/NodeCoordinator$HitTestSource;", "getPointerInputSource", "()Landroidx/compose/ui/node/NodeCoordinator$HitTestSource;", "SemanticsSource", "getSemanticsSource", "UnmeasuredError", "graphicsLayerScope", "Landroidx/compose/ui/graphics/ReusableGraphicsLayerScope;", "onCommitAffectingLayer", "Lkotlin/Function1;", "Landroidx/compose/ui/node/NodeCoordinator;", "", "onCommitAffectingLayerParams", "tmpLayerPositionalProperties", "Landroidx/compose/ui/node/LayerPositionalProperties;", "tmpMatrix", "Landroidx/compose/ui/graphics/Matrix;", "[F", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final androidx.compose.ui.node.NodeCoordinator.HitTestSource getPointerInputSource() {
                r1 = this;
                androidx.compose.ui.node.NodeCoordinator$HitTestSource r0 = androidx.compose.ui.node.NodeCoordinator.access$getPointerInputSource$cp()
                return r0
        }

        public final androidx.compose.ui.node.NodeCoordinator.HitTestSource getSemanticsSource() {
                r1 = this;
                androidx.compose.ui.node.NodeCoordinator$HitTestSource r0 = androidx.compose.ui.node.NodeCoordinator.access$getSemanticsSource$cp()
                return r0
        }
    }

    /* compiled from: NodeCoordinator.kt */
    @kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J:\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH&ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0010H&ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0005H&ø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006\u0018À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/node/NodeCoordinator$HitTestSource;", "", "childHitTest", "", "layoutNode", "Landroidx/compose/ui/node/LayoutNode;", "pointerPosition", "Landroidx/compose/ui/geometry/Offset;", "hitTestResult", "Landroidx/compose/ui/node/HitTestResult;", "isTouchEvent", "", "isInLayer", "childHitTest-YqVAtuI", "(Landroidx/compose/ui/node/LayoutNode;JLandroidx/compose/ui/node/HitTestResult;ZZ)V", "entityType", "Landroidx/compose/ui/node/NodeKind;", "entityType-OLwlOKw", "()I", "interceptOutOfBoundsChildEvents", "node", "Landroidx/compose/ui/Modifier$Node;", "shouldHitTestChildren", "parentLayoutNode", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public interface HitTestSource {
        /* renamed from: childHitTest-YqVAtuI */
        void mo5405childHitTestYqVAtuI(androidx.compose.ui.node.LayoutNode r1, long r2, androidx.compose.ui.node.HitTestResult r4, boolean r5, boolean r6);

        /* renamed from: entityType-OLwlOKw */
        int mo5406entityTypeOLwlOKw();

        boolean interceptOutOfBoundsChildEvents(androidx.compose.ui.Modifier.Node r1);

        boolean shouldHitTestChildren(androidx.compose.ui.node.LayoutNode r1);
    }

    static {
            androidx.compose.ui.node.NodeCoordinator$Companion r0 = new androidx.compose.ui.node.NodeCoordinator$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.node.NodeCoordinator.Companion = r0
            androidx.compose.ui.node.NodeCoordinator$Companion$onCommitAffectingLayerParams$1 r0 = androidx.compose.ui.node.NodeCoordinator$Companion$onCommitAffectingLayerParams$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.ui.node.NodeCoordinator.onCommitAffectingLayerParams = r0
            androidx.compose.ui.node.NodeCoordinator$Companion$onCommitAffectingLayer$1 r0 = androidx.compose.ui.node.NodeCoordinator$Companion$onCommitAffectingLayer$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.ui.node.NodeCoordinator.onCommitAffectingLayer = r0
            androidx.compose.ui.graphics.ReusableGraphicsLayerScope r0 = new androidx.compose.ui.graphics.ReusableGraphicsLayerScope
            r0.<init>()
            androidx.compose.ui.node.NodeCoordinator.graphicsLayerScope = r0
            androidx.compose.ui.node.LayerPositionalProperties r0 = new androidx.compose.ui.node.LayerPositionalProperties
            r0.<init>()
            androidx.compose.ui.node.NodeCoordinator.tmpLayerPositionalProperties = r0
            r0 = 1
            float[] r0 = androidx.compose.ui.graphics.Matrix.m4071constructorimpl$default(r1, r0, r1)
            androidx.compose.ui.node.NodeCoordinator.tmpMatrix = r0
            androidx.compose.ui.node.NodeCoordinator$Companion$PointerInputSource$1 r0 = new androidx.compose.ui.node.NodeCoordinator$Companion$PointerInputSource$1
            r0.<init>()
            androidx.compose.ui.node.NodeCoordinator$HitTestSource r0 = (androidx.compose.ui.node.NodeCoordinator.HitTestSource) r0
            androidx.compose.ui.node.NodeCoordinator.PointerInputSource = r0
            androidx.compose.ui.node.NodeCoordinator$Companion$SemanticsSource$1 r0 = new androidx.compose.ui.node.NodeCoordinator$Companion$SemanticsSource$1
            r0.<init>()
            androidx.compose.ui.node.NodeCoordinator$HitTestSource r0 = (androidx.compose.ui.node.NodeCoordinator.HitTestSource) r0
            androidx.compose.ui.node.NodeCoordinator.SemanticsSource = r0
            return
    }

    public NodeCoordinator(androidx.compose.ui.node.LayoutNode r3) {
            r2 = this;
            r2.<init>()
            r2.layoutNode = r3
            androidx.compose.ui.node.LayoutNode r3 = r2.getLayoutNode()
            androidx.compose.ui.unit.Density r3 = r3.getDensity()
            r2.layerDensity = r3
            androidx.compose.ui.node.LayoutNode r3 = r2.getLayoutNode()
            androidx.compose.ui.unit.LayoutDirection r3 = r3.getLayoutDirection()
            r2.layerLayoutDirection = r3
            r3 = 1061997773(0x3f4ccccd, float:0.8)
            r2.lastLayerAlpha = r3
            androidx.compose.ui.unit.IntOffset$Companion r3 = androidx.compose.ui.unit.IntOffset.Companion
            long r0 = r3.m6437getZeronOccac()
            r2.position = r0
            androidx.compose.ui.node.NodeCoordinator$drawBlock$1 r3 = new androidx.compose.ui.node.NodeCoordinator$drawBlock$1
            r3.<init>(r2)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r2.drawBlock = r3
            androidx.compose.ui.node.NodeCoordinator$invalidateParentLayer$1 r3 = new androidx.compose.ui.node.NodeCoordinator$invalidateParentLayer$1
            r3.<init>(r2)
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            r2.invalidateParentLayer = r3
            return
    }

    public static final /* synthetic */ void access$drawContainedDrawModifiers(androidx.compose.ui.node.NodeCoordinator r0, androidx.compose.ui.graphics.Canvas r1, androidx.compose.ui.graphics.layer.GraphicsLayer r2) {
            r0.drawContainedDrawModifiers(r1, r2)
            return
    }

    public static final /* synthetic */ androidx.compose.ui.graphics.ReusableGraphicsLayerScope access$getGraphicsLayerScope$cp() {
            androidx.compose.ui.graphics.ReusableGraphicsLayerScope r0 = androidx.compose.ui.node.NodeCoordinator.graphicsLayerScope
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.node.LayerPositionalProperties access$getLayerPositionalProperties$p(androidx.compose.ui.node.NodeCoordinator r0) {
            androidx.compose.ui.node.LayerPositionalProperties r0 = r0.layerPositionalProperties
            return r0
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function1 access$getOnCommitAffectingLayer$cp() {
            kotlin.jvm.functions.Function1<androidx.compose.ui.node.NodeCoordinator, kotlin.Unit> r0 = androidx.compose.ui.node.NodeCoordinator.onCommitAffectingLayer
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.node.NodeCoordinator.HitTestSource access$getPointerInputSource$cp() {
            androidx.compose.ui.node.NodeCoordinator$HitTestSource r0 = androidx.compose.ui.node.NodeCoordinator.PointerInputSource
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.node.NodeCoordinator.HitTestSource access$getSemanticsSource$cp() {
            androidx.compose.ui.node.NodeCoordinator$HitTestSource r0 = androidx.compose.ui.node.NodeCoordinator.SemanticsSource
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.node.OwnerSnapshotObserver access$getSnapshotObserver(androidx.compose.ui.node.NodeCoordinator r0) {
            androidx.compose.ui.node.OwnerSnapshotObserver r0 = r0.getSnapshotObserver()
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.node.LayerPositionalProperties access$getTmpLayerPositionalProperties$cp() {
            androidx.compose.ui.node.LayerPositionalProperties r0 = androidx.compose.ui.node.NodeCoordinator.tmpLayerPositionalProperties
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.Modifier.Node access$headNode(androidx.compose.ui.node.NodeCoordinator r0, boolean r1) {
            androidx.compose.ui.Modifier$Node r0 = r0.headNode(r1)
            return r0
    }

    /* renamed from: access$hit-1hIXUjU  reason: not valid java name */
    public static final /* synthetic */ void m5376access$hit1hIXUjU(androidx.compose.ui.node.NodeCoordinator r0, androidx.compose.ui.Modifier.Node r1, androidx.compose.ui.node.NodeCoordinator.HitTestSource r2, long r3, androidx.compose.ui.node.HitTestResult r5, boolean r6, boolean r7) {
            r0.m5383hit1hIXUjU(r1, r2, r3, r5, r6, r7)
            return
    }

    /* renamed from: access$hitNear-JHbHoSQ  reason: not valid java name */
    public static final /* synthetic */ void m5377access$hitNearJHbHoSQ(androidx.compose.ui.node.NodeCoordinator r0, androidx.compose.ui.Modifier.Node r1, androidx.compose.ui.node.NodeCoordinator.HitTestSource r2, long r3, androidx.compose.ui.node.HitTestResult r5, boolean r6, boolean r7, float r8) {
            r0.m5384hitNearJHbHoSQ(r1, r2, r3, r5, r6, r7, r8)
            return
    }

    public static final /* synthetic */ void access$setLastLayerDrawingWasSkipped$p(androidx.compose.ui.node.NodeCoordinator r0, boolean r1) {
            r0.lastLayerDrawingWasSkipped = r1
            return
    }

    /* renamed from: access$setMeasurementConstraints-BRTryo0  reason: not valid java name */
    public static final /* synthetic */ void m5378access$setMeasurementConstraintsBRTryo0(androidx.compose.ui.node.NodeCoordinator r0, long r1) {
            r0.m5238setMeasurementConstraintsBRTryo0(r1)
            return
    }

    /* renamed from: access$speculativeHit-JHbHoSQ  reason: not valid java name */
    public static final /* synthetic */ void m5379access$speculativeHitJHbHoSQ(androidx.compose.ui.node.NodeCoordinator r0, androidx.compose.ui.Modifier.Node r1, androidx.compose.ui.node.NodeCoordinator.HitTestSource r2, long r3, androidx.compose.ui.node.HitTestResult r5, boolean r6, boolean r7, float r8) {
            r0.m5387speculativeHitJHbHoSQ(r1, r2, r3, r5, r6, r7, r8)
            return
    }

    private final void ancestorToLocal(androidx.compose.ui.node.NodeCoordinator r2, androidx.compose.ui.geometry.MutableRect r3, boolean r4) {
            r1 = this;
            if (r2 != r1) goto L3
            return
        L3:
            androidx.compose.ui.node.NodeCoordinator r0 = r1.wrappedBy
            if (r0 == 0) goto La
            r0.ancestorToLocal(r2, r3, r4)
        La:
            r1.fromParentRect(r3, r4)
            return
    }

    /* renamed from: ancestorToLocal-S_NoaFU  reason: not valid java name */
    private final long m5380ancestorToLocalS_NoaFU(androidx.compose.ui.node.NodeCoordinator r3, long r4, boolean r6) {
            r2 = this;
            if (r3 != r2) goto L3
            return r4
        L3:
            androidx.compose.ui.node.NodeCoordinator r0 = r2.wrappedBy
            if (r0 == 0) goto L17
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r1 == 0) goto Le
            goto L17
        Le:
            long r3 = r0.m5380ancestorToLocalS_NoaFU(r3, r4, r6)
            long r3 = r2.m5393fromParentPosition8S9VItk(r3, r6)
            return r3
        L17:
            long r3 = r2.m5393fromParentPosition8S9VItk(r4, r6)
            return r3
    }

    private final void drawContainedDrawModifiers(androidx.compose.ui.graphics.Canvas r9, androidx.compose.ui.graphics.layer.GraphicsLayer r10) {
            r8 = this;
            r0 = 4
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            androidx.compose.ui.Modifier$Node r6 = r8.m5396headH91voCI(r0)
            if (r6 != 0) goto Lf
            r8.performDraw(r9, r10)
            goto L25
        Lf:
            androidx.compose.ui.node.LayoutNode r0 = r8.getLayoutNode()
            androidx.compose.ui.node.LayoutNodeDrawScope r1 = r0.getMDrawScope$ui_release()
            long r2 = r8.mo5183getSizeYbymL2g()
            long r3 = androidx.compose.ui.unit.IntSizeKt.m6481toSizeozmzZPI(r2)
            r2 = r9
            r5 = r8
            r7 = r10
            r1.m5337draweZhPAX0$ui_release(r2, r3, r5, r6, r7)
        L25:
            return
    }

    /* renamed from: fromParentPosition-8S9VItk$default  reason: not valid java name */
    public static /* synthetic */ long m5381fromParentPosition8S9VItk$default(androidx.compose.ui.node.NodeCoordinator r0, long r1, boolean r3, int r4, java.lang.Object r5) {
            if (r5 != 0) goto Lc
            r4 = r4 & 2
            if (r4 == 0) goto L7
            r3 = 1
        L7:
            long r0 = r0.m5393fromParentPosition8S9VItk(r1, r3)
            return r0
        Lc:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: fromParentPosition-8S9VItk"
            r0.<init>(r1)
            throw r0
    }

    private final void fromParentRect(androidx.compose.ui.geometry.MutableRect r3, boolean r4) {
            r2 = this;
            long r0 = r2.mo5353getPositionnOccac()
            int r0 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r0)
            float r1 = r3.getLeft()
            float r0 = (float) r0
            float r1 = r1 - r0
            r3.setLeft(r1)
            float r1 = r3.getRight()
            float r1 = r1 - r0
            r3.setRight(r1)
            long r0 = r2.mo5353getPositionnOccac()
            int r0 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r0)
            float r1 = r3.getTop()
            float r0 = (float) r0
            float r1 = r1 - r0
            r3.setTop(r1)
            float r1 = r3.getBottom()
            float r1 = r1 - r0
            r3.setBottom(r1)
            androidx.compose.ui.node.OwnedLayer r0 = r2.layer
            if (r0 == 0) goto L59
            r1 = 1
            r0.mapBounds(r3, r1)
            boolean r0 = r2.isClipping
            if (r0 == 0) goto L59
            if (r4 == 0) goto L59
            long r0 = r2.mo5183getSizeYbymL2g()
            int r4 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r0)
            float r4 = (float) r4
            long r0 = r2.mo5183getSizeYbymL2g()
            int r0 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r0)
            float r0 = (float) r0
            r1 = 0
            r3.intersect(r1, r1, r4, r0)
            r3.isEmpty()
        L59:
            return
    }

    private static /* synthetic */ void getDrawBlock$annotations() {
            return
    }

    private final androidx.compose.ui.node.OwnerSnapshotObserver getSnapshotObserver() {
            r1 = this;
            androidx.compose.ui.node.LayoutNode r0 = r1.getLayoutNode()
            androidx.compose.ui.node.Owner r0 = androidx.compose.ui.node.LayoutNodeKt.requireOwner(r0)
            androidx.compose.ui.node.OwnerSnapshotObserver r0 = r0.getSnapshotObserver()
            return r0
    }

    /* renamed from: hasNode-H91voCI  reason: not valid java name */
    private final boolean m5382hasNodeH91voCI(int r3) {
            r2 = this;
            boolean r0 = androidx.compose.ui.node.NodeKindKt.m5419getIncludeSelfInTraversalH91voCI(r3)
            androidx.compose.ui.Modifier$Node r0 = r2.headNode(r0)
            r1 = 0
            if (r0 == 0) goto L15
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            boolean r3 = androidx.compose.ui.node.DelegatableNodeKt.m5295has64DMado(r0, r3)
            r0 = 1
            if (r3 != r0) goto L15
            r1 = r0
        L15:
            return r1
    }

    private final androidx.compose.ui.Modifier.Node headNode(boolean r2) {
            r1 = this;
            androidx.compose.ui.node.LayoutNode r0 = r1.getLayoutNode()
            androidx.compose.ui.node.NodeCoordinator r0 = r0.getOuterCoordinator$ui_release()
            if (r0 != r1) goto L17
            androidx.compose.ui.node.LayoutNode r2 = r1.getLayoutNode()
            androidx.compose.ui.node.NodeChain r2 = r2.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r2 = r2.getHead$ui_release()
            goto L33
        L17:
            r0 = 0
            if (r2 == 0) goto L29
            androidx.compose.ui.node.NodeCoordinator r2 = r1.wrappedBy
            if (r2 == 0) goto L32
            androidx.compose.ui.Modifier$Node r2 = r2.getTail()
            if (r2 == 0) goto L32
            androidx.compose.ui.Modifier$Node r2 = r2.getChild$ui_release()
            goto L33
        L29:
            androidx.compose.ui.node.NodeCoordinator r2 = r1.wrappedBy
            if (r2 == 0) goto L32
            androidx.compose.ui.Modifier$Node r2 = r2.getTail()
            goto L33
        L32:
            r2 = r0
        L33:
            return r2
    }

    /* renamed from: hit-1hIXUjU  reason: not valid java name */
    private final void m5383hit1hIXUjU(androidx.compose.ui.Modifier.Node r12, androidx.compose.ui.node.NodeCoordinator.HitTestSource r13, long r14, androidx.compose.ui.node.HitTestResult r16, boolean r17, boolean r18) {
            r11 = this;
            r9 = r12
            if (r9 != 0) goto L10
            r0 = r11
            r1 = r13
            r2 = r14
            r4 = r16
            r5 = r17
            r6 = r18
            r0.mo5319hitTestChildYqVAtuI(r1, r2, r4, r5, r6)
            goto L29
        L10:
            androidx.compose.ui.node.NodeCoordinator$hit$1 r10 = new androidx.compose.ui.node.NodeCoordinator$hit$1
            r0 = r10
            r1 = r11
            r2 = r12
            r3 = r13
            r4 = r14
            r6 = r16
            r7 = r17
            r8 = r18
            r0.<init>(r1, r2, r3, r4, r6, r7, r8)
            kotlin.jvm.functions.Function0 r10 = (kotlin.jvm.functions.Function0) r10
            r0 = r16
            r1 = r18
            r0.hit(r12, r1, r10)
        L29:
            return
    }

    /* renamed from: hitNear-JHbHoSQ  reason: not valid java name */
    private final void m5384hitNearJHbHoSQ(androidx.compose.ui.Modifier.Node r13, androidx.compose.ui.node.NodeCoordinator.HitTestSource r14, long r15, androidx.compose.ui.node.HitTestResult r17, boolean r18, boolean r19, float r20) {
            r12 = this;
            r10 = r13
            if (r10 != 0) goto L10
            r0 = r12
            r1 = r14
            r2 = r15
            r4 = r17
            r5 = r18
            r6 = r19
            r0.mo5319hitTestChildYqVAtuI(r1, r2, r4, r5, r6)
            goto L2d
        L10:
            androidx.compose.ui.node.NodeCoordinator$hitNear$1 r11 = new androidx.compose.ui.node.NodeCoordinator$hitNear$1
            r0 = r11
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
            r6 = r17
            r7 = r18
            r8 = r19
            r9 = r20
            r0.<init>(r1, r2, r3, r4, r6, r7, r8, r9)
            kotlin.jvm.functions.Function0 r11 = (kotlin.jvm.functions.Function0) r11
            r0 = r17
            r1 = r19
            r2 = r20
            r0.hitInMinimumTouchTarget(r13, r2, r1, r11)
        L2d:
            return
    }

    /* renamed from: offsetFromEdge-MK-Hz9U  reason: not valid java name */
    private final long m5385offsetFromEdgeMKHz9U(long r4) {
            r3 = this;
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r4)
            r1 = 0
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r2 >= 0) goto Lb
            float r0 = -r0
            goto L11
        Lb:
            int r2 = r3.getMeasuredWidth()
            float r2 = (float) r2
            float r0 = r0 - r2
        L11:
            float r0 = java.lang.Math.max(r1, r0)
            float r4 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r4)
            int r5 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r5 >= 0) goto L1f
            float r4 = -r4
            goto L25
        L1f:
            int r5 = r3.getMeasuredHeight()
            float r5 = (float) r5
            float r4 = r4 - r5
        L25:
            float r4 = java.lang.Math.max(r1, r4)
            long r4 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r4)
            return r4
    }

    /* renamed from: placeSelf-MLgxB_4  reason: not valid java name */
    private final void m5386placeSelfMLgxB_4(long r5, float r7, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> r8, androidx.compose.ui.graphics.layer.GraphicsLayer r9) {
            r4 = this;
            r0 = 2
            r1 = 0
            r2 = 0
            if (r9 == 0) goto L4a
            r3 = 1
            if (r8 != 0) goto La
            r8 = r3
            goto Lb
        La:
            r8 = r1
        Lb:
            if (r8 != 0) goto L12
            java.lang.String r8 = "both ways to create layers shouldn't be used together"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalArgumentException(r8)
        L12:
            androidx.compose.ui.graphics.layer.GraphicsLayer r8 = r4.explicitLayer
            if (r8 == r9) goto L1d
            r4.explicitLayer = r2
            updateLayerBlock$default(r4, r2, r1, r0, r2)
            r4.explicitLayer = r9
        L1d:
            androidx.compose.ui.node.OwnedLayer r8 = r4.layer
            if (r8 != 0) goto L56
            androidx.compose.ui.node.LayoutNode r8 = r4.getLayoutNode()
            androidx.compose.ui.node.Owner r8 = androidx.compose.ui.node.LayoutNodeKt.requireOwner(r8)
            kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.Canvas, androidx.compose.ui.graphics.layer.GraphicsLayer, kotlin.Unit> r0 = r4.drawBlock
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r4.invalidateParentLayer
            androidx.compose.ui.node.OwnedLayer r8 = r8.createLayer(r0, r1, r9)
            long r0 = r4.m5234getMeasuredSizeYbymL2g()
            r8.mo5461resizeozmzZPI(r0)
            r8.mo5460movegyyYBs(r5)
            r4.layer = r8
            androidx.compose.ui.node.LayoutNode r8 = r4.getLayoutNode()
            r8.setInnerLayerCoordinatorIsDirty$ui_release(r3)
            kotlin.jvm.functions.Function0<kotlin.Unit> r8 = r4.invalidateParentLayer
            r8.invoke()
            goto L56
        L4a:
            androidx.compose.ui.graphics.layer.GraphicsLayer r9 = r4.explicitLayer
            if (r9 == 0) goto L53
            r4.explicitLayer = r2
            updateLayerBlock$default(r4, r2, r1, r0, r2)
        L53:
            updateLayerBlock$default(r4, r8, r1, r0, r2)
        L56:
            long r8 = r4.mo5353getPositionnOccac()
            boolean r8 = androidx.compose.ui.unit.IntOffset.m6426equalsimpl0(r8, r5)
            if (r8 != 0) goto L95
            r4.m5401setPositiongyyYBs(r5)
            androidx.compose.ui.node.LayoutNode r8 = r4.getLayoutNode()
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r8 = r8.getLayoutDelegate$ui_release()
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r8 = r8.getMeasurePassDelegate$ui_release()
            r8.notifyChildrenUsingCoordinatesWhilePlacing()
            androidx.compose.ui.node.OwnedLayer r8 = r4.layer
            if (r8 == 0) goto L7a
            r8.mo5460movegyyYBs(r5)
            goto L81
        L7a:
            androidx.compose.ui.node.NodeCoordinator r5 = r4.wrappedBy
            if (r5 == 0) goto L81
            r5.invalidateLayer()
        L81:
            r4.invalidateAlignmentLinesFromPositionChange(r4)
            androidx.compose.ui.node.LayoutNode r5 = r4.getLayoutNode()
            androidx.compose.ui.node.Owner r5 = r5.getOwner$ui_release()
            if (r5 == 0) goto L95
            androidx.compose.ui.node.LayoutNode r6 = r4.getLayoutNode()
            r5.onLayoutChange(r6)
        L95:
            r4.zIndex = r7
            boolean r5 = r4.isPlacingForAlignment$ui_release()
            if (r5 != 0) goto La4
            androidx.compose.ui.layout.MeasureResult r5 = r4.getMeasureResult$ui_release()
            r4.captureRulers$ui_release(r5)
        La4:
            return
    }

    public static /* synthetic */ void rectInParent$ui_release$default(androidx.compose.ui.node.NodeCoordinator r0, androidx.compose.ui.geometry.MutableRect r1, boolean r2, boolean r3, int r4, java.lang.Object r5) {
            if (r5 != 0) goto Lb
            r4 = r4 & 4
            if (r4 == 0) goto L7
            r3 = 0
        L7:
            r0.rectInParent$ui_release(r1, r2, r3)
            return
        Lb:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: rectInParent"
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: speculativeHit-JHbHoSQ  reason: not valid java name */
    private final void m5387speculativeHitJHbHoSQ(androidx.compose.ui.Modifier.Node r13, androidx.compose.ui.node.NodeCoordinator.HitTestSource r14, long r15, androidx.compose.ui.node.HitTestResult r17, boolean r18, boolean r19, float r20) {
            r12 = this;
            r10 = r13
            if (r10 != 0) goto L10
            r0 = r12
            r1 = r14
            r2 = r15
            r4 = r17
            r5 = r18
            r6 = r19
            r0.mo5319hitTestChildYqVAtuI(r1, r2, r4, r5, r6)
            goto L51
        L10:
            r3 = r14
            boolean r0 = r14.interceptOutOfBoundsChildEvents(r13)
            if (r0 == 0) goto L31
            androidx.compose.ui.node.NodeCoordinator$speculativeHit$1 r11 = new androidx.compose.ui.node.NodeCoordinator$speculativeHit$1
            r0 = r11
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
            r6 = r17
            r7 = r18
            r8 = r19
            r9 = r20
            r0.<init>(r1, r2, r3, r4, r6, r7, r8, r9)
            kotlin.jvm.functions.Function0 r11 = (kotlin.jvm.functions.Function0) r11
            r0 = r17
            r0.speculativeHit(r13, r9, r8, r11)
            goto L51
        L31:
            r0 = r17
            r8 = r19
            r9 = r20
            r1 = r10
            androidx.compose.ui.node.DelegatableNode r1 = (androidx.compose.ui.node.DelegatableNode) r1
            int r2 = r14.mo5406entityTypeOLwlOKw()
            r4 = 2
            int r4 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r4)
            androidx.compose.ui.Modifier$Node r2 = androidx.compose.ui.node.NodeCoordinatorKt.m5407access$nextUntilhw7D004(r1, r2, r4)
            r1 = r12
            r3 = r14
            r4 = r15
            r6 = r17
            r7 = r18
            r1.m5387speculativeHitJHbHoSQ(r2, r3, r4, r6, r7, r8, r9)
        L51:
            return
    }

    private final androidx.compose.ui.node.NodeCoordinator toCoordinator(androidx.compose.ui.layout.LayoutCoordinates r2) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.compose.ui.layout.LookaheadLayoutCoordinates
            if (r0 == 0) goto L8
            r0 = r2
            androidx.compose.ui.layout.LookaheadLayoutCoordinates r0 = (androidx.compose.ui.layout.LookaheadLayoutCoordinates) r0
            goto L9
        L8:
            r0 = 0
        L9:
            if (r0 == 0) goto L11
            androidx.compose.ui.node.NodeCoordinator r0 = r0.getCoordinator()
            if (r0 != 0) goto L19
        L11:
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            r0 = r2
            androidx.compose.ui.node.NodeCoordinator r0 = (androidx.compose.ui.node.NodeCoordinator) r0
        L19:
            return r0
    }

    /* renamed from: toParentPosition-8S9VItk$default  reason: not valid java name */
    public static /* synthetic */ long m5388toParentPosition8S9VItk$default(androidx.compose.ui.node.NodeCoordinator r0, long r1, boolean r3, int r4, java.lang.Object r5) {
            if (r5 != 0) goto Lc
            r4 = r4 & 2
            if (r4 == 0) goto L7
            r3 = 1
        L7:
            long r0 = r0.m5402toParentPosition8S9VItk(r1, r3)
            return r0
        Lc:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: toParentPosition-8S9VItk"
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: transformFromAncestor-EL8BTi8  reason: not valid java name */
    private final void m5389transformFromAncestorEL8BTi8(androidx.compose.ui.node.NodeCoordinator r7, float[] r8) {
            r6 = this;
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r6)
            if (r0 != 0) goto L48
            androidx.compose.ui.node.NodeCoordinator r0 = r6.wrappedBy
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r0.m5389transformFromAncestorEL8BTi8(r7, r8)
            long r0 = r6.mo5353getPositionnOccac()
            androidx.compose.ui.unit.IntOffset$Companion r7 = androidx.compose.ui.unit.IntOffset.Companion
            long r2 = r7.m6437getZeronOccac()
            boolean r7 = androidx.compose.ui.unit.IntOffset.m6426equalsimpl0(r0, r2)
            if (r7 != 0) goto L41
            float[] r7 = androidx.compose.ui.node.NodeCoordinator.tmpMatrix
            androidx.compose.ui.graphics.Matrix.m4080resetimpl(r7)
            long r0 = r6.mo5353getPositionnOccac()
            int r0 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r0)
            float r0 = (float) r0
            float r1 = -r0
            long r2 = r6.mo5353getPositionnOccac()
            int r0 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r2)
            float r0 = (float) r0
            float r2 = -r0
            r4 = 4
            r5 = 0
            r3 = 0
            r0 = r7
            androidx.compose.ui.graphics.Matrix.m4091translateimpl$default(r0, r1, r2, r3, r4, r5)
            androidx.compose.ui.graphics.Matrix.m4088timesAssign58bKbWc(r8, r7)
        L41:
            androidx.compose.ui.node.OwnedLayer r7 = r6.layer
            if (r7 == 0) goto L48
            r7.mo5457inverseTransform58bKbWc(r8)
        L48:
            return
    }

    /* renamed from: transformToAncestor-EL8BTi8  reason: not valid java name */
    private final void m5390transformToAncestorEL8BTi8(androidx.compose.ui.node.NodeCoordinator r11, float[] r12) {
            r10 = this;
            r0 = r10
        L1:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r11)
            if (r1 != 0) goto L3d
            androidx.compose.ui.node.OwnedLayer r1 = r0.layer
            if (r1 == 0) goto Le
            r1.mo5462transform58bKbWc(r12)
        Le:
            long r1 = r0.mo5353getPositionnOccac()
            androidx.compose.ui.unit.IntOffset$Companion r3 = androidx.compose.ui.unit.IntOffset.Companion
            long r3 = r3.m6437getZeronOccac()
            boolean r3 = androidx.compose.ui.unit.IntOffset.m6426equalsimpl0(r1, r3)
            if (r3 != 0) goto L37
            float[] r3 = androidx.compose.ui.node.NodeCoordinator.tmpMatrix
            androidx.compose.ui.graphics.Matrix.m4080resetimpl(r3)
            int r4 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r1)
            float r5 = (float) r4
            int r1 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r1)
            float r6 = (float) r1
            r8 = 4
            r9 = 0
            r7 = 0
            r4 = r3
            androidx.compose.ui.graphics.Matrix.m4091translateimpl$default(r4, r5, r6, r7, r8, r9)
            androidx.compose.ui.graphics.Matrix.m4088timesAssign58bKbWc(r12, r3)
        L37:
            androidx.compose.ui.node.NodeCoordinator r0 = r0.wrappedBy
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            goto L1
        L3d:
            return
    }

    public static /* synthetic */ void updateLayerBlock$default(androidx.compose.ui.node.NodeCoordinator r0, kotlin.jvm.functions.Function1 r1, boolean r2, int r3, java.lang.Object r4) {
            if (r4 != 0) goto Lb
            r3 = r3 & 2
            if (r3 == 0) goto L7
            r2 = 0
        L7:
            r0.updateLayerBlock(r1, r2)
            return
        Lb:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: updateLayerBlock"
            r0.<init>(r1)
            throw r0
    }

    private final void updateLayerParameters(boolean r8) {
            r7 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r7.explicitLayer
            if (r0 == 0) goto L5
            return
        L5:
            androidx.compose.ui.node.OwnedLayer r0 = r7.layer
            if (r0 == 0) goto L86
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> r1 = r7.layerBlock
            if (r1 == 0) goto L7a
            androidx.compose.ui.graphics.ReusableGraphicsLayerScope r2 = androidx.compose.ui.node.NodeCoordinator.graphicsLayerScope
            r2.reset()
            androidx.compose.ui.node.LayoutNode r3 = r7.getLayoutNode()
            androidx.compose.ui.unit.Density r3 = r3.getDensity()
            r2.setGraphicsDensity$ui_release(r3)
            androidx.compose.ui.node.LayoutNode r3 = r7.getLayoutNode()
            androidx.compose.ui.unit.LayoutDirection r3 = r3.getLayoutDirection()
            r2.setLayoutDirection$ui_release(r3)
            long r3 = r7.mo5183getSizeYbymL2g()
            long r3 = androidx.compose.ui.unit.IntSizeKt.m6481toSizeozmzZPI(r3)
            r2.m4152setSizeuvyYCjk(r3)
            androidx.compose.ui.node.OwnerSnapshotObserver r3 = r7.getSnapshotObserver()
            r4 = r7
            androidx.compose.ui.node.OwnerScope r4 = (androidx.compose.ui.node.OwnerScope) r4
            kotlin.jvm.functions.Function1<androidx.compose.ui.node.NodeCoordinator, kotlin.Unit> r5 = androidx.compose.ui.node.NodeCoordinator.onCommitAffectingLayerParams
            androidx.compose.ui.node.NodeCoordinator$updateLayerParameters$1 r6 = new androidx.compose.ui.node.NodeCoordinator$updateLayerParameters$1
            r6.<init>(r1)
            kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
            r3.observeReads$ui_release(r4, r5, r6)
            androidx.compose.ui.node.LayerPositionalProperties r1 = r7.layerPositionalProperties
            if (r1 != 0) goto L51
            androidx.compose.ui.node.LayerPositionalProperties r1 = new androidx.compose.ui.node.LayerPositionalProperties
            r1.<init>()
            r7.layerPositionalProperties = r1
        L51:
            r3 = r2
            androidx.compose.ui.graphics.GraphicsLayerScope r3 = (androidx.compose.ui.graphics.GraphicsLayerScope) r3
            r1.copyFrom(r3)
            r0.updateLayerProperties(r2)
            boolean r0 = r2.getClip()
            r7.isClipping = r0
            float r0 = r2.getAlpha()
            r7.lastLayerAlpha = r0
            if (r8 == 0) goto L94
            androidx.compose.ui.node.LayoutNode r8 = r7.getLayoutNode()
            androidx.compose.ui.node.Owner r8 = r8.getOwner$ui_release()
            if (r8 == 0) goto L94
            androidx.compose.ui.node.LayoutNode r0 = r7.getLayoutNode()
            r8.onLayoutChange(r0)
            goto L94
        L7a:
            java.lang.String r8 = "updateLayerParameters requires a non-null layerBlock"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateExceptionForNullCheck(r8)
            kotlin.KotlinNothingValueException r8 = new kotlin.KotlinNothingValueException
            r8.<init>()
            throw r8
        L86:
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> r8 = r7.layerBlock
            if (r8 != 0) goto L8c
            r8 = 1
            goto L8d
        L8c:
            r8 = 0
        L8d:
            if (r8 != 0) goto L94
            java.lang.String r8 = "null layer with a non-null layerBlock"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r8)
        L94:
            return
    }

    static /* synthetic */ void updateLayerParameters$default(androidx.compose.ui.node.NodeCoordinator r0, boolean r1, int r2, java.lang.Object r3) {
            if (r3 != 0) goto Lb
            r3 = 1
            r2 = r2 & r3
            if (r2 == 0) goto L7
            r1 = r3
        L7:
            r0.updateLayerParameters(r1)
            return
        Lb:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: updateLayerParameters"
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: calculateMinimumTouchTargetPadding-E7KxVPU  reason: not valid java name */
    protected final long m5391calculateMinimumTouchTargetPaddingE7KxVPU(long r3) {
            r2 = this;
            float r0 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r3)
            int r1 = r2.getMeasuredWidth()
            float r1 = (float) r1
            float r0 = r0 - r1
            float r3 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r3)
            int r4 = r2.getMeasuredHeight()
            float r4 = (float) r4
            float r3 = r3 - r4
            r4 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r4
            r1 = 0
            float r0 = java.lang.Math.max(r1, r0)
            float r3 = r3 / r4
            float r3 = java.lang.Math.max(r1, r3)
            long r3 = androidx.compose.ui.geometry.SizeKt.Size(r0, r3)
            return r3
    }

    /* renamed from: distanceInMinimumTouchTarget-tz77jQw  reason: not valid java name */
    protected final float m5392distanceInMinimumTouchTargettz77jQw(long r4, long r6) {
            r3 = this;
            int r0 = r3.getMeasuredWidth()
            float r0 = (float) r0
            float r1 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r6)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r1 = 2139095040(0x7f800000, float:Infinity)
            if (r0 < 0) goto L1d
            int r0 = r3.getMeasuredHeight()
            float r0 = (float) r0
            float r2 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r6)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L1d
            return r1
        L1d:
            long r6 = r3.m5391calculateMinimumTouchTargetPaddingE7KxVPU(r6)
            float r0 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r6)
            float r6 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r6)
            long r4 = r3.m5385offsetFromEdgeMKHz9U(r4)
            r7 = 0
            int r2 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r2 > 0) goto L36
            int r7 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r7 <= 0) goto L4a
        L36:
            float r7 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r4)
            int r7 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r7 > 0) goto L4a
            float r7 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r4)
            int r6 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
            if (r6 > 0) goto L4a
            float r1 = androidx.compose.ui.geometry.Offset.m3598getDistanceSquaredimpl(r4)
        L4a:
            return r1
    }

    public final void draw(androidx.compose.ui.graphics.Canvas r4, androidx.compose.ui.graphics.layer.GraphicsLayer r5) {
            r3 = this;
            androidx.compose.ui.node.OwnedLayer r0 = r3.layer
            if (r0 == 0) goto L8
            r0.drawLayer(r4, r5)
            goto L25
        L8:
            long r0 = r3.mo5353getPositionnOccac()
            int r0 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r0)
            float r0 = (float) r0
            long r1 = r3.mo5353getPositionnOccac()
            int r1 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r1)
            float r1 = (float) r1
            r4.translate(r0, r1)
            r3.drawContainedDrawModifiers(r4, r5)
            float r5 = -r0
            float r0 = -r1
            r4.translate(r5, r0)
        L25:
            return
    }

    protected final void drawBorder(androidx.compose.ui.graphics.Canvas r6, androidx.compose.ui.graphics.Paint r7) {
            r5 = this;
            androidx.compose.ui.geometry.Rect r0 = new androidx.compose.ui.geometry.Rect
            long r1 = r5.m5234getMeasuredSizeYbymL2g()
            int r1 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r1)
            float r1 = (float) r1
            r2 = 1056964608(0x3f000000, float:0.5)
            float r1 = r1 - r2
            long r3 = r5.m5234getMeasuredSizeYbymL2g()
            int r3 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r3)
            float r3 = (float) r3
            float r3 = r3 - r2
            r0.<init>(r2, r2, r1, r3)
            r6.drawRect(r0, r7)
            return
    }

    public abstract void ensureLookaheadDelegateCreated();

    public final androidx.compose.ui.node.NodeCoordinator findCommonAncestor$ui_release(androidx.compose.ui.node.NodeCoordinator r5) {
            r4 = this;
            androidx.compose.ui.node.LayoutNode r0 = r5.getLayoutNode()
            androidx.compose.ui.node.LayoutNode r1 = r4.getLayoutNode()
            if (r0 != r1) goto L43
            androidx.compose.ui.Modifier$Node r0 = r5.getTail()
            androidx.compose.ui.Modifier$Node r1 = r4.getTail()
            androidx.compose.ui.node.DelegatableNode r1 = (androidx.compose.ui.node.DelegatableNode) r1
            r2 = 2
            int r2 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r2)
            androidx.compose.ui.Modifier$Node r3 = r1.getNode()
            boolean r3 = r3.isAttached()
            if (r3 != 0) goto L29
            java.lang.String r3 = "visitLocalAncestors called on an unattached node"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r3)
        L29:
            androidx.compose.ui.Modifier$Node r1 = r1.getNode()
            androidx.compose.ui.Modifier$Node r1 = r1.getParent$ui_release()
        L31:
            if (r1 == 0) goto L42
            int r3 = r1.getKindSet$ui_release()
            r3 = r3 & r2
            if (r3 == 0) goto L3d
            if (r1 != r0) goto L3d
            return r5
        L3d:
            androidx.compose.ui.Modifier$Node r1 = r1.getParent$ui_release()
            goto L31
        L42:
            return r4
        L43:
            int r2 = r0.getDepth$ui_release()
            int r3 = r1.getDepth$ui_release()
            if (r2 <= r3) goto L55
            androidx.compose.ui.node.LayoutNode r0 = r0.getParent$ui_release()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            goto L43
        L55:
            int r2 = r1.getDepth$ui_release()
            int r3 = r0.getDepth$ui_release()
            if (r2 <= r3) goto L67
            androidx.compose.ui.node.LayoutNode r1 = r1.getParent$ui_release()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            goto L55
        L67:
            if (r0 == r1) goto L7e
            androidx.compose.ui.node.LayoutNode r0 = r0.getParent$ui_release()
            androidx.compose.ui.node.LayoutNode r1 = r1.getParent$ui_release()
            if (r0 == 0) goto L76
            if (r1 == 0) goto L76
            goto L67
        L76:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "layouts are not part of the same hierarchy"
            r5.<init>(r0)
            throw r5
        L7e:
            androidx.compose.ui.node.LayoutNode r2 = r4.getLayoutNode()
            if (r1 != r2) goto L86
            r5 = r4
            goto L91
        L86:
            androidx.compose.ui.node.LayoutNode r1 = r5.getLayoutNode()
            if (r0 != r1) goto L8d
            goto L91
        L8d:
            androidx.compose.ui.node.NodeCoordinator r5 = r0.getInnerCoordinator$ui_release()
        L91:
            return r5
    }

    /* renamed from: fromParentPosition-8S9VItk  reason: not valid java name */
    public long m5393fromParentPosition8S9VItk(long r3, boolean r5) {
            r2 = this;
            if (r5 != 0) goto L9
            boolean r5 = r2.isPlacedUnderMotionFrameOfReference()
            if (r5 == 0) goto L9
            goto L11
        L9:
            long r0 = r2.mo5353getPositionnOccac()
            long r3 = androidx.compose.ui.unit.IntOffsetKt.m6439minusNvtHpc(r3, r0)
        L11:
            androidx.compose.ui.node.OwnedLayer r5 = r2.layer
            if (r5 == 0) goto L1a
            r0 = 1
            long r3 = r5.mo5459mapOffset8S9VItk(r3, r0)
        L1a:
            return r3
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public androidx.compose.ui.node.AlignmentLinesOwner getAlignmentLinesOwner() {
            r1 = this;
            androidx.compose.ui.node.LayoutNode r0 = r1.getLayoutNode()
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r0.getLayoutDelegate$ui_release()
            androidx.compose.ui.node.AlignmentLinesOwner r0 = r0.getAlignmentLinesOwner$ui_release()
            return r0
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public androidx.compose.ui.node.LookaheadCapablePlaceable getChild() {
            r1 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r1.wrapped
            androidx.compose.ui.node.LookaheadCapablePlaceable r0 = (androidx.compose.ui.node.LookaheadCapablePlaceable) r0
            return r0
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public androidx.compose.ui.layout.LayoutCoordinates getCoordinates() {
            r1 = this;
            r0 = r1
            androidx.compose.ui.layout.LayoutCoordinates r0 = (androidx.compose.ui.layout.LayoutCoordinates) r0
            return r0
    }

    @Override // androidx.compose.ui.unit.Density
    public float getDensity() {
            r1 = this;
            androidx.compose.ui.node.LayoutNode r0 = r1.getLayoutNode()
            androidx.compose.ui.unit.Density r0 = r0.getDensity()
            float r0 = r0.getDensity()
            return r0
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public float getFontScale() {
            r1 = this;
            androidx.compose.ui.node.LayoutNode r0 = r1.getLayoutNode()
            androidx.compose.ui.unit.Density r0 = r0.getDensity()
            float r0 = r0.getFontScale()
            return r0
    }

    public final boolean getForceMeasureWithLookaheadConstraints$ui_release() {
            r1 = this;
            boolean r0 = r1.forceMeasureWithLookaheadConstraints
            return r0
    }

    public final boolean getForcePlaceWithLookaheadOffset$ui_release() {
            r1 = this;
            boolean r0 = r1.forcePlaceWithLookaheadOffset
            return r0
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public boolean getHasMeasureResult() {
            r1 = this;
            androidx.compose.ui.layout.MeasureResult r0 = r1._measureResult
            if (r0 == 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public boolean getIntroducesMotionFrameOfReference() {
            r1 = this;
            boolean r0 = r1.isPlacedUnderMotionFrameOfReference()
            return r0
    }

    public final boolean getLastLayerDrawingWasSkipped$ui_release() {
            r1 = this;
            boolean r0 = r1.lastLayerDrawingWasSkipped
            return r0
    }

    /* renamed from: getLastMeasurementConstraints-msEJaDk$ui_release  reason: not valid java name */
    public final long m5394getLastMeasurementConstraintsmsEJaDk$ui_release() {
            r2 = this;
            long r0 = r2.m5235getMeasurementConstraintsmsEJaDk()
            return r0
    }

    public final androidx.compose.ui.node.OwnedLayer getLayer() {
            r1 = this;
            androidx.compose.ui.node.OwnedLayer r0 = r1.layer
            return r0
    }

    protected final kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> getLayerBlock() {
            r1 = this;
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> r0 = r1.layerBlock
            return r0
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
    public androidx.compose.ui.unit.LayoutDirection getLayoutDirection() {
            r1 = this;
            androidx.compose.ui.node.LayoutNode r0 = r1.getLayoutNode()
            androidx.compose.ui.unit.LayoutDirection r0 = r0.getLayoutDirection()
            return r0
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable, androidx.compose.ui.node.MeasureScopeWithLayoutNode
    public androidx.compose.ui.node.LayoutNode getLayoutNode() {
            r1 = this;
            androidx.compose.ui.node.LayoutNode r0 = r1.layoutNode
            return r0
    }

    public abstract androidx.compose.ui.node.LookaheadDelegate getLookaheadDelegate();

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public androidx.compose.ui.layout.MeasureResult getMeasureResult$ui_release() {
            r2 = this;
            androidx.compose.ui.layout.MeasureResult r0 = r2._measureResult
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Asking for measurement result of unmeasured layout modifier"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: getMinimumTouchTargetSize-NH-jbRc  reason: not valid java name */
    public final long m5395getMinimumTouchTargetSizeNHjbRc() {
            r3 = this;
            androidx.compose.ui.unit.Density r0 = r3.layerDensity
            androidx.compose.ui.node.LayoutNode r1 = r3.getLayoutNode()
            androidx.compose.ui.platform.ViewConfiguration r1 = r1.getViewConfiguration()
            long r1 = r1.mo5331getMinimumTouchTargetSizeMYxV2XQ()
            long r0 = r0.mo374toSizeXkaWNTQ(r1)
            return r0
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public androidx.compose.ui.node.LookaheadCapablePlaceable getParent() {
            r1 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r1.wrappedBy
            androidx.compose.ui.node.LookaheadCapablePlaceable r0 = (androidx.compose.ui.node.LookaheadCapablePlaceable) r0
            return r0
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final androidx.compose.ui.layout.LayoutCoordinates getParentCoordinates() {
            r1 = this;
            boolean r0 = r1.isAttached()
            if (r0 != 0) goto Lb
            java.lang.String r0 = "LayoutCoordinate operations are only valid when isAttached is true"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        Lb:
            r1.onCoordinatesUsed$ui_release()
            androidx.compose.ui.node.NodeCoordinator r0 = r1.wrappedBy
            androidx.compose.ui.layout.LayoutCoordinates r0 = (androidx.compose.ui.layout.LayoutCoordinates) r0
            return r0
    }

    @Override // androidx.compose.ui.layout.Measured, androidx.compose.ui.layout.IntrinsicMeasurable
    public java.lang.Object getParentData() {
            r12 = this;
            androidx.compose.ui.node.LayoutNode r0 = r12.getLayoutNode()
            androidx.compose.ui.node.NodeChain r0 = r0.getNodes$ui_release()
            r1 = 64
            int r2 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            boolean r0 = r0.m5371hasH91voCI$ui_release(r2)
            r2 = 0
            if (r0 == 0) goto La6
            r12.getTail()
            kotlin.jvm.internal.Ref$ObjectRef r0 = new kotlin.jvm.internal.Ref$ObjectRef
            r0.<init>()
            androidx.compose.ui.node.LayoutNode r3 = r12.getLayoutNode()
            androidx.compose.ui.node.NodeChain r3 = r3.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r3 = r3.getTail$ui_release()
        L29:
            if (r3 == 0) goto La3
            int r4 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            int r5 = r3.getKindSet$ui_release()
            r4 = r4 & r5
            if (r4 == 0) goto L9e
            int r4 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            r6 = r2
            r5 = r3
        L3c:
            if (r5 == 0) goto L9e
            boolean r7 = r5 instanceof androidx.compose.ui.node.ParentDataModifierNode
            if (r7 == 0) goto L55
            androidx.compose.ui.node.ParentDataModifierNode r5 = (androidx.compose.ui.node.ParentDataModifierNode) r5
            androidx.compose.ui.node.LayoutNode r7 = r12.getLayoutNode()
            androidx.compose.ui.unit.Density r7 = r7.getDensity()
            T r8 = r0.element
            java.lang.Object r5 = r5.modifyParentData(r7, r8)
            r0.element = r5
            goto L99
        L55:
            int r7 = r5.getKindSet$ui_release()
            r7 = r7 & r4
            if (r7 == 0) goto L99
            boolean r7 = r5 instanceof androidx.compose.ui.node.DelegatingNode
            if (r7 == 0) goto L99
            r7 = r5
            androidx.compose.ui.node.DelegatingNode r7 = (androidx.compose.ui.node.DelegatingNode) r7
            androidx.compose.ui.Modifier$Node r7 = r7.getDelegate$ui_release()
            r8 = 0
            r9 = r8
        L69:
            r10 = 1
            if (r7 == 0) goto L96
            int r11 = r7.getKindSet$ui_release()
            r11 = r11 & r4
            if (r11 == 0) goto L91
            int r9 = r9 + 1
            if (r9 != r10) goto L79
            r5 = r7
            goto L91
        L79:
            if (r6 != 0) goto L84
            androidx.compose.runtime.collection.MutableVector r6 = new androidx.compose.runtime.collection.MutableVector
            r10 = 16
            androidx.compose.ui.Modifier$Node[] r10 = new androidx.compose.ui.Modifier.Node[r10]
            r6.<init>(r10, r8)
        L84:
            if (r5 == 0) goto L8c
            if (r6 == 0) goto L8b
            r6.add(r5)
        L8b:
            r5 = r2
        L8c:
            if (r6 == 0) goto L91
            r6.add(r7)
        L91:
            androidx.compose.ui.Modifier$Node r7 = r7.getChild$ui_release()
            goto L69
        L96:
            if (r9 != r10) goto L99
            goto L3c
        L99:
            androidx.compose.ui.Modifier$Node r5 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r6)
            goto L3c
        L9e:
            androidx.compose.ui.Modifier$Node r3 = r3.getParent$ui_release()
            goto L29
        La3:
            T r0 = r0.element
            return r0
        La6:
            return r2
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final androidx.compose.ui.layout.LayoutCoordinates getParentLayoutCoordinates() {
            r1 = this;
            boolean r0 = r1.isAttached()
            if (r0 != 0) goto Lb
            java.lang.String r0 = "LayoutCoordinate operations are only valid when isAttached is true"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        Lb:
            r1.onCoordinatesUsed$ui_release()
            androidx.compose.ui.node.LayoutNode r0 = r1.getLayoutNode()
            androidx.compose.ui.node.NodeCoordinator r0 = r0.getOuterCoordinator$ui_release()
            androidx.compose.ui.node.NodeCoordinator r0 = r0.wrappedBy
            androidx.compose.ui.layout.LayoutCoordinates r0 = (androidx.compose.ui.layout.LayoutCoordinates) r0
            return r0
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    /* renamed from: getPosition-nOcc-ac */
    public long mo5353getPositionnOccac() {
            r2 = this;
            long r0 = r2.position
            return r0
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public java.util.Set<androidx.compose.ui.layout.AlignmentLine> getProvidedAlignmentLines() {
            r6 = this;
            r0 = 0
            r1 = r6
            r2 = r0
        L3:
            if (r1 == 0) goto L2e
            androidx.compose.ui.layout.MeasureResult r3 = r1._measureResult
            if (r3 == 0) goto Le
            java.util.Map r3 = r3.getAlignmentLines()
            goto Lf
        Le:
            r3 = r0
        Lf:
            if (r3 == 0) goto L2b
            boolean r4 = r3.isEmpty()
            r5 = 1
            r4 = r4 ^ r5
            if (r4 != r5) goto L2b
            if (r2 != 0) goto L22
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            java.util.Set r2 = (java.util.Set) r2
        L22:
            java.util.Set r3 = r3.keySet()
            java.util.Collection r3 = (java.util.Collection) r3
            r2.addAll(r3)
        L2b:
            androidx.compose.ui.node.NodeCoordinator r1 = r1.wrapped
            goto L3
        L2e:
            if (r2 != 0) goto L34
            java.util.Set r2 = kotlin.collections.SetsKt.emptySet()
        L34:
            return r2
    }

    protected final androidx.compose.ui.geometry.MutableRect getRectCache() {
            r2 = this;
            androidx.compose.ui.geometry.MutableRect r0 = r2._rectCache
            if (r0 != 0) goto Lc
            androidx.compose.ui.geometry.MutableRect r0 = new androidx.compose.ui.geometry.MutableRect
            r1 = 0
            r0.<init>(r1, r1, r1, r1)
            r2._rectCache = r0
        Lc:
            return r0
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: getSize-YbymL2g */
    public final long mo5183getSizeYbymL2g() {
            r2 = this;
            long r0 = r2.m5234getMeasuredSizeYbymL2g()
            return r0
    }

    public abstract androidx.compose.ui.Modifier.Node getTail();

    public final androidx.compose.ui.node.NodeCoordinator getWrapped$ui_release() {
            r1 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r1.wrapped
            return r0
    }

    public final androidx.compose.ui.node.NodeCoordinator getWrappedBy$ui_release() {
            r1 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r1.wrappedBy
            return r0
    }

    public final float getZIndex() {
            r1 = this;
            float r0 = r1.zIndex
            return r0
    }

    /* renamed from: head-H91voCI  reason: not valid java name */
    public final androidx.compose.ui.Modifier.Node m5396headH91voCI(int r4) {
            r3 = this;
            boolean r0 = androidx.compose.ui.node.NodeKindKt.m5419getIncludeSelfInTraversalH91voCI(r4)
            androidx.compose.ui.Modifier$Node r1 = r3.getTail()
            if (r0 == 0) goto Lb
            goto L12
        Lb:
            androidx.compose.ui.Modifier$Node r1 = r1.getParent$ui_release()
            if (r1 != 0) goto L12
            goto L2e
        L12:
            androidx.compose.ui.Modifier$Node r0 = access$headNode(r3, r0)
        L16:
            if (r0 == 0) goto L2e
            int r2 = r0.getAggregateChildKindSet$ui_release()
            r2 = r2 & r4
            if (r2 == 0) goto L2e
            int r2 = r0.getKindSet$ui_release()
            r2 = r2 & r4
            if (r2 == 0) goto L27
            return r0
        L27:
            if (r0 == r1) goto L2e
            androidx.compose.ui.Modifier$Node r0 = r0.getChild$ui_release()
            goto L16
        L2e:
            r4 = 0
            return r4
    }

    /* renamed from: hitTest-YqVAtuI  reason: not valid java name */
    public final void m5397hitTestYqVAtuI(androidx.compose.ui.node.NodeCoordinator.HitTestSource r11, long r12, androidx.compose.ui.node.HitTestResult r14, boolean r15, boolean r16) {
            r10 = this;
            r9 = r10
            r3 = r12
            r5 = r14
            int r0 = r11.mo5406entityTypeOLwlOKw()
            androidx.compose.ui.Modifier$Node r1 = r10.m5396headH91voCI(r0)
            boolean r0 = r10.m5404withinLayerBoundsk4lQ0M(r12)
            if (r0 != 0) goto L39
            if (r15 == 0) goto L89
            long r6 = r10.m5395getMinimumTouchTargetSizeNHjbRc()
            float r8 = r10.m5392distanceInMinimumTouchTargettz77jQw(r12, r6)
            boolean r0 = java.lang.Float.isInfinite(r8)
            if (r0 != 0) goto L89
            boolean r0 = java.lang.Float.isNaN(r8)
            if (r0 != 0) goto L89
            r0 = 0
            boolean r0 = r14.isHitInMinimumTouchTargetBetter(r8, r0)
            if (r0 == 0) goto L89
            r7 = 0
            r0 = r10
            r2 = r11
            r3 = r12
            r5 = r14
            r6 = r15
            r0.m5384hitNearJHbHoSQ(r1, r2, r3, r5, r6, r7, r8)
            goto L89
        L39:
            if (r1 != 0) goto L3f
            r10.mo5319hitTestChildYqVAtuI(r11, r12, r14, r15, r16)
            goto L89
        L3f:
            boolean r0 = r10.m5398isPointerInBoundsk4lQ0M(r12)
            if (r0 == 0) goto L50
            r0 = r10
            r2 = r11
            r3 = r12
            r5 = r14
            r6 = r15
            r7 = r16
            r0.m5383hit1hIXUjU(r1, r2, r3, r5, r6, r7)
            goto L89
        L50:
            if (r15 != 0) goto L55
            r0 = 2139095040(0x7f800000, float:Infinity)
            goto L5d
        L55:
            long r6 = r10.m5395getMinimumTouchTargetSizeNHjbRc()
            float r0 = r10.m5392distanceInMinimumTouchTargettz77jQw(r12, r6)
        L5d:
            r8 = r0
            boolean r0 = java.lang.Float.isInfinite(r8)
            if (r0 != 0) goto L7d
            boolean r0 = java.lang.Float.isNaN(r8)
            if (r0 != 0) goto L7d
            r7 = r16
            boolean r0 = r14.isHitInMinimumTouchTargetBetter(r8, r7)
            if (r0 == 0) goto L7f
            r0 = r10
            r2 = r11
            r3 = r12
            r5 = r14
            r6 = r15
            r7 = r16
            r0.m5384hitNearJHbHoSQ(r1, r2, r3, r5, r6, r7, r8)
            goto L89
        L7d:
            r7 = r16
        L7f:
            r0 = r10
            r2 = r11
            r3 = r12
            r5 = r14
            r6 = r15
            r7 = r16
            r0.m5387speculativeHitJHbHoSQ(r1, r2, r3, r5, r6, r7, r8)
        L89:
            return
    }

    /* renamed from: hitTestChild-YqVAtuI */
    public void mo5319hitTestChildYqVAtuI(androidx.compose.ui.node.NodeCoordinator.HitTestSource r8, long r9, androidx.compose.ui.node.HitTestResult r11, boolean r12, boolean r13) {
            r7 = this;
            androidx.compose.ui.node.NodeCoordinator r6 = r7.wrapped
            if (r6 == 0) goto L14
            r4 = 2
            r5 = 0
            r3 = 0
            r0 = r6
            r1 = r9
            long r2 = m5381fromParentPosition8S9VItk$default(r0, r1, r3, r4, r5)
            r1 = r8
            r4 = r11
            r5 = r12
            r6 = r13
            r0.m5397hitTestYqVAtuI(r1, r2, r4, r5, r6)
        L14:
            return
    }

    public void invalidateLayer() {
            r1 = this;
            androidx.compose.ui.node.OwnedLayer r0 = r1.layer
            if (r0 == 0) goto L8
            r0.invalidate()
            goto Lf
        L8:
            androidx.compose.ui.node.NodeCoordinator r0 = r1.wrappedBy
            if (r0 == 0) goto Lf
            r0.invalidateLayer()
        Lf:
            return
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public boolean isAttached() {
            r1 = this;
            androidx.compose.ui.Modifier$Node r0 = r1.getTail()
            boolean r0 = r0.isAttached()
            return r0
    }

    /* renamed from: isPointerInBounds-k-4lQ0M  reason: not valid java name */
    protected final boolean m5398isPointerInBoundsk4lQ0M(long r3) {
            r2 = this;
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            r4 = 0
            int r1 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r1 < 0) goto L25
            int r4 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r4 < 0) goto L25
            int r4 = r2.getMeasuredWidth()
            float r4 = (float) r4
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 >= 0) goto L25
            int r4 = r2.getMeasuredHeight()
            float r4 = (float) r4
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 >= 0) goto L25
            r3 = 1
            goto L26
        L25:
            r3 = 0
        L26:
            return r3
    }

    public final boolean isTransparent() {
            r2 = this;
            androidx.compose.ui.node.OwnedLayer r0 = r2.layer
            if (r0 == 0) goto Ld
            float r0 = r2.lastLayerAlpha
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto Ld
            r0 = 1
            return r0
        Ld:
            androidx.compose.ui.node.NodeCoordinator r0 = r2.wrappedBy
            if (r0 == 0) goto L16
            boolean r0 = r0.isTransparent()
            return r0
        L16:
            r0 = 0
            return r0
    }

    @Override // androidx.compose.ui.node.OwnerScope
    public boolean isValidOwnerScope() {
            r1 = this;
            androidx.compose.ui.node.OwnedLayer r0 = r1.layer
            if (r0 == 0) goto L14
            boolean r0 = r1.released
            if (r0 != 0) goto L14
            androidx.compose.ui.node.LayoutNode r0 = r1.getLayoutNode()
            boolean r0 = r0.isAttached()
            if (r0 == 0) goto L14
            r0 = 1
            goto L15
        L14:
            r0 = 0
        L15:
            return r0
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public androidx.compose.ui.geometry.Rect localBoundingBoxOf(androidx.compose.ui.layout.LayoutCoordinates r10, boolean r11) {
            r9 = this;
            boolean r0 = r9.isAttached()
            if (r0 != 0) goto Lb
            java.lang.String r0 = "LayoutCoordinate operations are only valid when isAttached is true"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        Lb:
            boolean r0 = r10.isAttached()
            if (r0 != 0) goto L29
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LayoutCoordinates "
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r10)
            java.lang.String r1 = " is not attached!"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        L29:
            androidx.compose.ui.node.NodeCoordinator r0 = r9.toCoordinator(r10)
            r0.onCoordinatesUsed$ui_release()
            androidx.compose.ui.node.NodeCoordinator r1 = r9.findCommonAncestor$ui_release(r0)
            androidx.compose.ui.geometry.MutableRect r8 = r9.getRectCache()
            r2 = 0
            r8.setLeft(r2)
            r8.setTop(r2)
            long r2 = r10.mo5183getSizeYbymL2g()
            int r2 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r2)
            float r2 = (float) r2
            r8.setRight(r2)
            long r2 = r10.mo5183getSizeYbymL2g()
            int r10 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r2)
            float r10 = (float) r10
            r8.setBottom(r10)
        L57:
            if (r0 == r1) goto L75
            r6 = 4
            r7 = 0
            r5 = 0
            r2 = r0
            r3 = r8
            r4 = r11
            rectInParent$ui_release$default(r2, r3, r4, r5, r6, r7)
            boolean r10 = r8.isEmpty()
            if (r10 == 0) goto L6f
            androidx.compose.ui.geometry.Rect$Companion r10 = androidx.compose.ui.geometry.Rect.Companion
            androidx.compose.ui.geometry.Rect r10 = r10.getZero()
            return r10
        L6f:
            androidx.compose.ui.node.NodeCoordinator r0 = r0.wrappedBy
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            goto L57
        L75:
            r9.ancestorToLocal(r1, r8, r11)
            androidx.compose.ui.geometry.Rect r10 = androidx.compose.ui.geometry.MutableRectKt.toRect(r8)
            return r10
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: localPositionOf-R5De75A */
    public long mo5184localPositionOfR5De75A(androidx.compose.ui.layout.LayoutCoordinates r2, long r3) {
            r1 = this;
            r0 = 1
            long r2 = r1.mo5185localPositionOfS_NoaFU(r2, r3, r0)
            return r2
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: localPositionOf-S_NoaFU */
    public long mo5185localPositionOfS_NoaFU(androidx.compose.ui.layout.LayoutCoordinates r2, long r3, boolean r5) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.compose.ui.layout.LookaheadLayoutCoordinates
            if (r0 == 0) goto L1e
            r0 = r2
            androidx.compose.ui.layout.LookaheadLayoutCoordinates r0 = (androidx.compose.ui.layout.LookaheadLayoutCoordinates) r0
            androidx.compose.ui.node.NodeCoordinator r0 = r0.getCoordinator()
            r0.onCoordinatesUsed$ui_release()
            r0 = r1
            androidx.compose.ui.layout.LayoutCoordinates r0 = (androidx.compose.ui.layout.LayoutCoordinates) r0
            long r3 = androidx.compose.ui.geometry.Offset.m3608unaryMinusF1C5BW0(r3)
            long r2 = r2.mo5185localPositionOfS_NoaFU(r0, r3, r5)
            long r2 = androidx.compose.ui.geometry.Offset.m3608unaryMinusF1C5BW0(r2)
            return r2
        L1e:
            androidx.compose.ui.node.NodeCoordinator r2 = r1.toCoordinator(r2)
            r2.onCoordinatesUsed$ui_release()
            androidx.compose.ui.node.NodeCoordinator r0 = r1.findCommonAncestor$ui_release(r2)
        L29:
            if (r2 == r0) goto L35
            long r3 = r2.m5402toParentPosition8S9VItk(r3, r5)
            androidx.compose.ui.node.NodeCoordinator r2 = r2.wrappedBy
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            goto L29
        L35:
            long r2 = r1.m5380ancestorToLocalS_NoaFU(r0, r3, r5)
            return r2
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: localToRoot-MK-Hz9U */
    public long mo5186localToRootMKHz9U(long r8) {
            r7 = this;
            boolean r0 = r7.isAttached()
            if (r0 != 0) goto Lb
            java.lang.String r0 = "LayoutCoordinate operations are only valid when isAttached is true"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        Lb:
            r7.onCoordinatesUsed$ui_release()
            r2 = r8
            r8 = r7
        L10:
            if (r8 == 0) goto L1d
            r5 = 2
            r6 = 0
            r4 = 0
            r1 = r8
            long r2 = m5388toParentPosition8S9VItk$default(r1, r2, r4, r5, r6)
            androidx.compose.ui.node.NodeCoordinator r8 = r8.wrappedBy
            goto L10
        L1d:
            return r2
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: localToScreen-MK-Hz9U */
    public long mo5187localToScreenMKHz9U(long r2) {
            r1 = this;
            boolean r0 = r1.isAttached()
            if (r0 != 0) goto Lb
            java.lang.String r0 = "LayoutCoordinate operations are only valid when isAttached is true"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        Lb:
            long r2 = r1.mo5186localToRootMKHz9U(r2)
            androidx.compose.ui.node.LayoutNode r0 = r1.getLayoutNode()
            androidx.compose.ui.node.Owner r0 = androidx.compose.ui.node.LayoutNodeKt.requireOwner(r0)
            long r2 = r0.mo5128localToScreenMKHz9U(r2)
            return r2
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: localToWindow-MK-Hz9U */
    public long mo5188localToWindowMKHz9U(long r2) {
            r1 = this;
            long r2 = r1.mo5186localToRootMKHz9U(r2)
            androidx.compose.ui.node.LayoutNode r0 = r1.getLayoutNode()
            androidx.compose.ui.node.Owner r0 = androidx.compose.ui.node.LayoutNodeKt.requireOwner(r0)
            long r2 = r0.mo5464calculatePositionInWindowMKHz9U(r2)
            return r2
    }

    public final void onCoordinatesUsed$ui_release() {
            r1 = this;
            androidx.compose.ui.node.LayoutNode r0 = r1.getLayoutNode()
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r0.getLayoutDelegate$ui_release()
            r0.onCoordinatesUsed()
            return
    }

    public void onLayoutModifierNodeChanged() {
            r1 = this;
            androidx.compose.ui.node.OwnedLayer r0 = r1.layer
            if (r0 == 0) goto L7
            r0.invalidate()
        L7:
            return
    }

    public final void onLayoutNodeAttach() {
            r2 = this;
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> r0 = r2.layerBlock
            r1 = 1
            r2.updateLayerBlock(r0, r1)
            androidx.compose.ui.node.OwnedLayer r0 = r2.layer
            if (r0 == 0) goto Ld
            r0.invalidate()
        Ld:
            return
    }

    protected void onMeasureResultChanged(int r10, int r11) {
            r9 = this;
            androidx.compose.ui.node.OwnedLayer r0 = r9.layer
            if (r0 == 0) goto Lc
            long r1 = androidx.compose.ui.unit.IntSizeKt.IntSize(r10, r11)
            r0.mo5461resizeozmzZPI(r1)
            goto L1d
        Lc:
            androidx.compose.ui.node.LayoutNode r0 = r9.getLayoutNode()
            boolean r0 = r0.isPlaced()
            if (r0 == 0) goto L1d
            androidx.compose.ui.node.NodeCoordinator r0 = r9.wrappedBy
            if (r0 == 0) goto L1d
            r0.invalidateLayer()
        L1d:
            long r10 = androidx.compose.ui.unit.IntSizeKt.IntSize(r10, r11)
            r9.m5237setMeasuredSizeozmzZPI(r10)
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> r10 = r9.layerBlock
            r11 = 0
            if (r10 == 0) goto L2c
            r9.updateLayerParameters(r11)
        L2c:
            r10 = 4
            int r10 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r10)
            boolean r0 = androidx.compose.ui.node.NodeKindKt.m5419getIncludeSelfInTraversalH91voCI(r10)
            androidx.compose.ui.Modifier$Node r1 = r9.getTail()
            if (r0 == 0) goto L3c
            goto L44
        L3c:
            androidx.compose.ui.Modifier$Node r1 = r1.getParent$ui_release()
            if (r1 != 0) goto L44
            goto Lb6
        L44:
            androidx.compose.ui.Modifier$Node r0 = access$headNode(r9, r0)
        L48:
            if (r0 == 0) goto Lb6
            int r2 = r0.getAggregateChildKindSet$ui_release()
            r2 = r2 & r10
            if (r2 == 0) goto Lb6
            int r2 = r0.getKindSet$ui_release()
            r2 = r2 & r10
            if (r2 == 0) goto Laf
            r2 = 0
            r3 = r0
            r4 = r2
        L5b:
            if (r3 == 0) goto Laf
            boolean r5 = r3 instanceof androidx.compose.ui.node.DrawModifierNode
            if (r5 == 0) goto L67
            androidx.compose.ui.node.DrawModifierNode r3 = (androidx.compose.ui.node.DrawModifierNode) r3
            r3.onMeasureResultChanged()
            goto Laa
        L67:
            int r5 = r3.getKindSet$ui_release()
            r5 = r5 & r10
            if (r5 == 0) goto Laa
            boolean r5 = r3 instanceof androidx.compose.ui.node.DelegatingNode
            if (r5 == 0) goto Laa
            r5 = r3
            androidx.compose.ui.node.DelegatingNode r5 = (androidx.compose.ui.node.DelegatingNode) r5
            androidx.compose.ui.Modifier$Node r5 = r5.getDelegate$ui_release()
            r6 = r11
        L7a:
            r7 = 1
            if (r5 == 0) goto La7
            int r8 = r5.getKindSet$ui_release()
            r8 = r8 & r10
            if (r8 == 0) goto La2
            int r6 = r6 + 1
            if (r6 != r7) goto L8a
            r3 = r5
            goto La2
        L8a:
            if (r4 != 0) goto L95
            androidx.compose.runtime.collection.MutableVector r4 = new androidx.compose.runtime.collection.MutableVector
            r7 = 16
            androidx.compose.ui.Modifier$Node[] r7 = new androidx.compose.ui.Modifier.Node[r7]
            r4.<init>(r7, r11)
        L95:
            if (r3 == 0) goto L9d
            if (r4 == 0) goto L9c
            r4.add(r3)
        L9c:
            r3 = r2
        L9d:
            if (r4 == 0) goto La2
            r4.add(r5)
        La2:
            androidx.compose.ui.Modifier$Node r5 = r5.getChild$ui_release()
            goto L7a
        La7:
            if (r6 != r7) goto Laa
            goto L5b
        Laa:
            androidx.compose.ui.Modifier$Node r3 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r4)
            goto L5b
        Laf:
            if (r0 == r1) goto Lb6
            androidx.compose.ui.Modifier$Node r0 = r0.getChild$ui_release()
            goto L48
        Lb6:
            androidx.compose.ui.node.LayoutNode r10 = r9.getLayoutNode()
            androidx.compose.ui.node.Owner r10 = r10.getOwner$ui_release()
            if (r10 == 0) goto Lc7
            androidx.compose.ui.node.LayoutNode r11 = r9.getLayoutNode()
            r10.onLayoutChange(r11)
        Lc7:
            return
    }

    public final void onMeasured() {
            r15 = this;
            r0 = 128(0x80, float:1.8E-43)
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            boolean r1 = r15.m5382hasNodeH91voCI(r1)
            if (r1 == 0) goto Lbb
            androidx.compose.runtime.snapshots.Snapshot$Companion r1 = androidx.compose.runtime.snapshots.Snapshot.Companion
            androidx.compose.runtime.snapshots.Snapshot r2 = r1.getCurrentThreadSnapshot()
            r3 = 0
            if (r2 == 0) goto L1a
            kotlin.jvm.functions.Function1 r4 = r2.getReadObserver()
            goto L1b
        L1a:
            r4 = r3
        L1b:
            androidx.compose.runtime.snapshots.Snapshot r5 = r1.makeCurrentNonObservable(r2)
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)     // Catch: java.lang.Throwable -> Lb6
            boolean r6 = androidx.compose.ui.node.NodeKindKt.m5419getIncludeSelfInTraversalH91voCI(r0)     // Catch: java.lang.Throwable -> Lb6
            if (r6 == 0) goto L2e
            androidx.compose.ui.Modifier$Node r7 = r15.getTail()     // Catch: java.lang.Throwable -> Lb6
            goto L3a
        L2e:
            androidx.compose.ui.Modifier$Node r7 = r15.getTail()     // Catch: java.lang.Throwable -> Lb6
            androidx.compose.ui.Modifier$Node r7 = r7.getParent$ui_release()     // Catch: java.lang.Throwable -> Lb6
            if (r7 != 0) goto L3a
            goto Lb0
        L3a:
            androidx.compose.ui.Modifier$Node r6 = access$headNode(r15, r6)     // Catch: java.lang.Throwable -> Lb6
        L3e:
            if (r6 == 0) goto Lb0
            int r8 = r6.getAggregateChildKindSet$ui_release()     // Catch: java.lang.Throwable -> Lb6
            r8 = r8 & r0
            if (r8 == 0) goto Lb0
            int r8 = r6.getKindSet$ui_release()     // Catch: java.lang.Throwable -> Lb6
            r8 = r8 & r0
            if (r8 == 0) goto La9
            r9 = r3
            r8 = r6
        L50:
            if (r8 == 0) goto La9
            boolean r10 = r8 instanceof androidx.compose.ui.node.LayoutAwareModifierNode     // Catch: java.lang.Throwable -> Lb6
            if (r10 == 0) goto L60
            androidx.compose.ui.node.LayoutAwareModifierNode r8 = (androidx.compose.ui.node.LayoutAwareModifierNode) r8     // Catch: java.lang.Throwable -> Lb6
            long r10 = r15.m5234getMeasuredSizeYbymL2g()     // Catch: java.lang.Throwable -> Lb6
            r8.mo363onRemeasuredozmzZPI(r10)     // Catch: java.lang.Throwable -> Lb6
            goto La4
        L60:
            int r10 = r8.getKindSet$ui_release()     // Catch: java.lang.Throwable -> Lb6
            r10 = r10 & r0
            if (r10 == 0) goto La4
            boolean r10 = r8 instanceof androidx.compose.ui.node.DelegatingNode     // Catch: java.lang.Throwable -> Lb6
            if (r10 == 0) goto La4
            r10 = r8
            androidx.compose.ui.node.DelegatingNode r10 = (androidx.compose.ui.node.DelegatingNode) r10     // Catch: java.lang.Throwable -> Lb6
            androidx.compose.ui.Modifier$Node r10 = r10.getDelegate$ui_release()     // Catch: java.lang.Throwable -> Lb6
            r11 = 0
            r12 = r11
        L74:
            r13 = 1
            if (r10 == 0) goto La1
            int r14 = r10.getKindSet$ui_release()     // Catch: java.lang.Throwable -> Lb6
            r14 = r14 & r0
            if (r14 == 0) goto L9c
            int r12 = r12 + 1
            if (r12 != r13) goto L84
            r8 = r10
            goto L9c
        L84:
            if (r9 != 0) goto L8f
            androidx.compose.runtime.collection.MutableVector r9 = new androidx.compose.runtime.collection.MutableVector     // Catch: java.lang.Throwable -> Lb6
            r13 = 16
            androidx.compose.ui.Modifier$Node[] r13 = new androidx.compose.ui.Modifier.Node[r13]     // Catch: java.lang.Throwable -> Lb6
            r9.<init>(r13, r11)     // Catch: java.lang.Throwable -> Lb6
        L8f:
            if (r8 == 0) goto L97
            if (r9 == 0) goto L96
            r9.add(r8)     // Catch: java.lang.Throwable -> Lb6
        L96:
            r8 = r3
        L97:
            if (r9 == 0) goto L9c
            r9.add(r10)     // Catch: java.lang.Throwable -> Lb6
        L9c:
            androidx.compose.ui.Modifier$Node r10 = r10.getChild$ui_release()     // Catch: java.lang.Throwable -> Lb6
            goto L74
        La1:
            if (r12 != r13) goto La4
            goto L50
        La4:
            androidx.compose.ui.Modifier$Node r8 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r9)     // Catch: java.lang.Throwable -> Lb6
            goto L50
        La9:
            if (r6 == r7) goto Lb0
            androidx.compose.ui.Modifier$Node r6 = r6.getChild$ui_release()     // Catch: java.lang.Throwable -> Lb6
            goto L3e
        Lb0:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lb6
            r1.restoreNonObservable(r2, r5, r4)
            goto Lbb
        Lb6:
            r0 = move-exception
            r1.restoreNonObservable(r2, r5, r4)
            throw r0
        Lbb:
            return
    }

    public final void onPlaced() {
            r11 = this;
            r0 = 128(0x80, float:1.8E-43)
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            boolean r1 = androidx.compose.ui.node.NodeKindKt.m5419getIncludeSelfInTraversalH91voCI(r0)
            androidx.compose.ui.Modifier$Node r2 = r11.getTail()
            if (r1 == 0) goto L11
            goto L19
        L11:
            androidx.compose.ui.Modifier$Node r2 = r2.getParent$ui_release()
            if (r2 != 0) goto L19
            goto L8f
        L19:
            androidx.compose.ui.Modifier$Node r1 = access$headNode(r11, r1)
        L1d:
            if (r1 == 0) goto L8f
            int r3 = r1.getAggregateChildKindSet$ui_release()
            r3 = r3 & r0
            if (r3 == 0) goto L8f
            int r3 = r1.getKindSet$ui_release()
            r3 = r3 & r0
            if (r3 == 0) goto L88
            r3 = 0
            r4 = r1
            r5 = r3
        L30:
            if (r4 == 0) goto L88
            boolean r6 = r4 instanceof androidx.compose.ui.node.LayoutAwareModifierNode
            if (r6 == 0) goto L3f
            androidx.compose.ui.node.LayoutAwareModifierNode r4 = (androidx.compose.ui.node.LayoutAwareModifierNode) r4
            r6 = r11
            androidx.compose.ui.layout.LayoutCoordinates r6 = (androidx.compose.ui.layout.LayoutCoordinates) r6
            r4.onPlaced(r6)
            goto L83
        L3f:
            int r6 = r4.getKindSet$ui_release()
            r6 = r6 & r0
            if (r6 == 0) goto L83
            boolean r6 = r4 instanceof androidx.compose.ui.node.DelegatingNode
            if (r6 == 0) goto L83
            r6 = r4
            androidx.compose.ui.node.DelegatingNode r6 = (androidx.compose.ui.node.DelegatingNode) r6
            androidx.compose.ui.Modifier$Node r6 = r6.getDelegate$ui_release()
            r7 = 0
            r8 = r7
        L53:
            r9 = 1
            if (r6 == 0) goto L80
            int r10 = r6.getKindSet$ui_release()
            r10 = r10 & r0
            if (r10 == 0) goto L7b
            int r8 = r8 + 1
            if (r8 != r9) goto L63
            r4 = r6
            goto L7b
        L63:
            if (r5 != 0) goto L6e
            androidx.compose.runtime.collection.MutableVector r5 = new androidx.compose.runtime.collection.MutableVector
            r9 = 16
            androidx.compose.ui.Modifier$Node[] r9 = new androidx.compose.ui.Modifier.Node[r9]
            r5.<init>(r9, r7)
        L6e:
            if (r4 == 0) goto L76
            if (r5 == 0) goto L75
            r5.add(r4)
        L75:
            r4 = r3
        L76:
            if (r5 == 0) goto L7b
            r5.add(r6)
        L7b:
            androidx.compose.ui.Modifier$Node r6 = r6.getChild$ui_release()
            goto L53
        L80:
            if (r8 != r9) goto L83
            goto L30
        L83:
            androidx.compose.ui.Modifier$Node r4 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r5)
            goto L30
        L88:
            if (r1 == r2) goto L8f
            androidx.compose.ui.Modifier$Node r1 = r1.getChild$ui_release()
            goto L1d
        L8f:
            return
    }

    public final void onRelease() {
            r1 = this;
            r0 = 1
            r1.released = r0
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.invalidateParentLayer
            r0.invoke()
            r1.releaseLayer()
            return
    }

    public void performDraw(androidx.compose.ui.graphics.Canvas r2, androidx.compose.ui.graphics.layer.GraphicsLayer r3) {
            r1 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r1.wrapped
            if (r0 == 0) goto L7
            r0.draw(r2, r3)
        L7:
            return
    }

    /* renamed from: performingMeasure-K40F9xA  reason: not valid java name */
    protected final androidx.compose.ui.layout.Placeable m5399performingMeasureK40F9xA(long r1, kotlin.jvm.functions.Function0<? extends androidx.compose.ui.layout.Placeable> r3) {
            r0 = this;
            m5378access$setMeasurementConstraintsBRTryo0(r0, r1)
            java.lang.Object r1 = r3.invoke()
            androidx.compose.ui.layout.Placeable r1 = (androidx.compose.ui.layout.Placeable) r1
            return r1
    }

    @Override // androidx.compose.ui.layout.Placeable
    /* renamed from: placeAt-f8xVGno */
    protected void mo5236placeAtf8xVGno(long r12, float r14, androidx.compose.ui.graphics.layer.GraphicsLayer r15) {
            r11 = this;
            boolean r0 = r11.forcePlaceWithLookaheadOffset
            if (r0 == 0) goto L17
            androidx.compose.ui.node.LookaheadDelegate r12 = r11.getLookaheadDelegate()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r12)
            long r1 = r12.mo5353getPositionnOccac()
            r4 = 0
            r0 = r11
            r3 = r14
            r5 = r15
            r0.m5386placeSelfMLgxB_4(r1, r3, r4, r5)
            goto L1f
        L17:
            r9 = 0
            r5 = r11
            r6 = r12
            r8 = r14
            r10 = r15
            r5.m5386placeSelfMLgxB_4(r6, r8, r9, r10)
        L1f:
            return
    }

    @Override // androidx.compose.ui.layout.Placeable
    /* renamed from: placeAt-f8xVGno */
    protected void mo5176placeAtf8xVGno(long r7, float r9, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> r10) {
            r6 = this;
            boolean r0 = r6.forcePlaceWithLookaheadOffset
            if (r0 == 0) goto L17
            androidx.compose.ui.node.LookaheadDelegate r0 = r6.getLookaheadDelegate()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            long r1 = r0.mo5353getPositionnOccac()
            r5 = 0
            r0 = r6
            r3 = r9
            r4 = r10
            r0.m5386placeSelfMLgxB_4(r1, r3, r4, r5)
            goto L1f
        L17:
            r5 = 0
            r0 = r6
            r1 = r7
            r3 = r9
            r4 = r10
            r0.m5386placeSelfMLgxB_4(r1, r3, r4, r5)
        L1f:
            return
    }

    /* renamed from: placeSelfApparentToRealOffset-MLgxB_4  reason: not valid java name */
    public final void m5400placeSelfApparentToRealOffsetMLgxB_4(long r9, float r11, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> r12, androidx.compose.ui.graphics.layer.GraphicsLayer r13) {
            r8 = this;
            long r0 = r8.m5233getApparentToRealOffsetnOccac()
            long r3 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r9, r0)
            r2 = r8
            r5 = r11
            r6 = r12
            r7 = r13
            r2.m5386placeSelfMLgxB_4(r3, r5, r6, r7)
            return
    }

    public final void rectInParent$ui_release(androidx.compose.ui.geometry.MutableRect r7, boolean r8, boolean r9) {
            r6 = this;
            androidx.compose.ui.node.OwnedLayer r0 = r6.layer
            if (r0 == 0) goto L57
            boolean r1 = r6.isClipping
            if (r1 == 0) goto L53
            if (r9 == 0) goto L34
            long r8 = r6.m5395getMinimumTouchTargetSizeNHjbRc()
            float r1 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r8)
            r2 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r2
            float r8 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r8)
            float r8 = r8 / r2
            float r9 = -r1
            float r2 = -r8
            long r3 = r6.mo5183getSizeYbymL2g()
            int r3 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r3)
            float r3 = (float) r3
            float r3 = r3 + r1
            long r4 = r6.mo5183getSizeYbymL2g()
            int r1 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r4)
            float r1 = (float) r1
            float r1 = r1 + r8
            r7.intersect(r9, r2, r3, r1)
            goto L4c
        L34:
            if (r8 == 0) goto L4c
            long r8 = r6.mo5183getSizeYbymL2g()
            int r8 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r8)
            float r8 = (float) r8
            long r1 = r6.mo5183getSizeYbymL2g()
            int r9 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r1)
            float r9 = (float) r9
            r1 = 0
            r7.intersect(r1, r1, r8, r9)
        L4c:
            boolean r8 = r7.isEmpty()
            if (r8 == 0) goto L53
            return
        L53:
            r8 = 0
            r0.mapBounds(r7, r8)
        L57:
            long r8 = r6.mo5353getPositionnOccac()
            int r8 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r8)
            float r9 = r7.getLeft()
            float r8 = (float) r8
            float r9 = r9 + r8
            r7.setLeft(r9)
            float r9 = r7.getRight()
            float r9 = r9 + r8
            r7.setRight(r9)
            long r8 = r6.mo5353getPositionnOccac()
            int r8 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r8)
            float r9 = r7.getTop()
            float r8 = (float) r8
            float r9 = r9 + r8
            r7.setTop(r9)
            float r9 = r7.getBottom()
            float r9 = r9 + r8
            r7.setBottom(r9)
            return
    }

    public final void releaseLayer() {
            r4 = this;
            androidx.compose.ui.node.OwnedLayer r0 = r4.layer
            if (r0 == 0) goto L18
            androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r4.explicitLayer
            r1 = 0
            if (r0 == 0) goto Lb
            r4.explicitLayer = r1
        Lb:
            r0 = 2
            r2 = 0
            updateLayerBlock$default(r4, r1, r2, r0, r1)
            androidx.compose.ui.node.LayoutNode r0 = r4.getLayoutNode()
            r3 = 1
            androidx.compose.ui.node.LayoutNode.requestRelayout$ui_release$default(r0, r2, r3, r1)
        L18:
            return
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public void replace$ui_release() {
            r4 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r4.explicitLayer
            if (r0 == 0) goto Le
            long r1 = r4.mo5353getPositionnOccac()
            float r3 = r4.zIndex
            r4.mo5236placeAtf8xVGno(r1, r3, r0)
            goto L19
        Le:
            long r0 = r4.mo5353getPositionnOccac()
            float r2 = r4.zIndex
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> r3 = r4.layerBlock
            r4.mo5176placeAtf8xVGno(r0, r2, r3)
        L19:
            return
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: screenToLocal-MK-Hz9U */
    public long mo5189screenToLocalMKHz9U(long r2) {
            r1 = this;
            boolean r0 = r1.isAttached()
            if (r0 != 0) goto Lb
            java.lang.String r0 = "LayoutCoordinate operations are only valid when isAttached is true"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        Lb:
            androidx.compose.ui.node.LayoutNode r0 = r1.getLayoutNode()
            androidx.compose.ui.node.Owner r0 = androidx.compose.ui.node.LayoutNodeKt.requireOwner(r0)
            long r2 = r0.mo5129screenToLocalMKHz9U(r2)
            r0 = r1
            androidx.compose.ui.layout.LayoutCoordinates r0 = (androidx.compose.ui.layout.LayoutCoordinates) r0
            androidx.compose.ui.layout.LayoutCoordinates r0 = androidx.compose.ui.layout.LayoutCoordinatesKt.findRootCoordinates(r0)
            long r2 = r1.mo5184localPositionOfR5De75A(r0, r2)
            return r2
    }

    public final void setForceMeasureWithLookaheadConstraints$ui_release(boolean r1) {
            r0 = this;
            r0.forceMeasureWithLookaheadConstraints = r1
            return
    }

    public final void setForcePlaceWithLookaheadOffset$ui_release(boolean r1) {
            r0 = this;
            r0.forcePlaceWithLookaheadOffset = r1
            return
    }

    protected abstract void setLookaheadDelegate(androidx.compose.ui.node.LookaheadDelegate r1);

    public void setMeasureResult$ui_release(androidx.compose.ui.layout.MeasureResult r4) {
            r3 = this;
            androidx.compose.ui.layout.MeasureResult r0 = r3._measureResult
            if (r4 == r0) goto L69
            r3._measureResult = r4
            if (r0 == 0) goto L1c
            int r1 = r4.getWidth()
            int r2 = r0.getWidth()
            if (r1 != r2) goto L1c
            int r1 = r4.getHeight()
            int r0 = r0.getHeight()
            if (r1 == r0) goto L27
        L1c:
            int r0 = r4.getWidth()
            int r1 = r4.getHeight()
            r3.onMeasureResultChanged(r0, r1)
        L27:
            java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> r0 = r3.oldAlignmentLines
            if (r0 == 0) goto L31
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L3b
        L31:
            java.util.Map r0 = r4.getAlignmentLines()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L69
        L3b:
            java.util.Map r0 = r4.getAlignmentLines()
            java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> r1 = r3.oldAlignmentLines
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L69
            androidx.compose.ui.node.AlignmentLinesOwner r0 = r3.getAlignmentLinesOwner()
            androidx.compose.ui.node.AlignmentLines r0 = r0.getAlignmentLines()
            r0.onAlignmentsChanged()
            java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> r0 = r3.oldAlignmentLines
            if (r0 != 0) goto L5f
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Map r0 = (java.util.Map) r0
            r3.oldAlignmentLines = r0
        L5f:
            r0.clear()
            java.util.Map r4 = r4.getAlignmentLines()
            r0.putAll(r4)
        L69:
            return
    }

    /* renamed from: setPosition--gyyYBs  reason: not valid java name */
    protected void m5401setPositiongyyYBs(long r1) {
            r0 = this;
            r0.position = r1
            return
    }

    public final void setWrapped$ui_release(androidx.compose.ui.node.NodeCoordinator r1) {
            r0 = this;
            r0.wrapped = r1
            return
    }

    public final void setWrappedBy$ui_release(androidx.compose.ui.node.NodeCoordinator r1) {
            r0 = this;
            r0.wrappedBy = r1
            return
    }

    protected final void setZIndex(float r1) {
            r0 = this;
            r0.zIndex = r1
            return
    }

    public final boolean shouldSharePointerInputWithSiblings() {
            r11 = this;
            r0 = 16
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            boolean r1 = androidx.compose.ui.node.NodeKindKt.m5419getIncludeSelfInTraversalH91voCI(r1)
            androidx.compose.ui.Modifier$Node r1 = r11.headNode(r1)
            r2 = 0
            if (r1 != 0) goto L12
            return r2
        L12:
            boolean r3 = r1.isAttached()
            if (r3 == 0) goto L9f
            androidx.compose.ui.node.DelegatableNode r1 = (androidx.compose.ui.node.DelegatableNode) r1
            int r3 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            androidx.compose.ui.Modifier$Node r4 = r1.getNode()
            boolean r4 = r4.isAttached()
            if (r4 != 0) goto L2e
            java.lang.String r4 = "visitLocalDescendants called on an unattached node"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r4)
        L2e:
            androidx.compose.ui.Modifier$Node r1 = r1.getNode()
            int r4 = r1.getAggregateChildKindSet$ui_release()
            r4 = r4 & r3
            if (r4 == 0) goto L9f
        L39:
            if (r1 == 0) goto L9f
            int r4 = r1.getKindSet$ui_release()
            r4 = r4 & r3
            if (r4 == 0) goto L9a
            r4 = 0
            r5 = r1
            r6 = r4
        L45:
            if (r5 == 0) goto L9a
            boolean r7 = r5 instanceof androidx.compose.ui.node.PointerInputModifierNode
            r8 = 1
            if (r7 == 0) goto L55
            androidx.compose.ui.node.PointerInputModifierNode r5 = (androidx.compose.ui.node.PointerInputModifierNode) r5
            boolean r5 = r5.sharePointerInputWithSiblings()
            if (r5 == 0) goto L95
            return r8
        L55:
            int r7 = r5.getKindSet$ui_release()
            r7 = r7 & r3
            if (r7 == 0) goto L95
            boolean r7 = r5 instanceof androidx.compose.ui.node.DelegatingNode
            if (r7 == 0) goto L95
            r7 = r5
            androidx.compose.ui.node.DelegatingNode r7 = (androidx.compose.ui.node.DelegatingNode) r7
            androidx.compose.ui.Modifier$Node r7 = r7.getDelegate$ui_release()
            r9 = r2
        L68:
            if (r7 == 0) goto L92
            int r10 = r7.getKindSet$ui_release()
            r10 = r10 & r3
            if (r10 == 0) goto L8d
            int r9 = r9 + 1
            if (r9 != r8) goto L77
            r5 = r7
            goto L8d
        L77:
            if (r6 != 0) goto L80
            androidx.compose.runtime.collection.MutableVector r6 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r10 = new androidx.compose.ui.Modifier.Node[r0]
            r6.<init>(r10, r2)
        L80:
            if (r5 == 0) goto L88
            if (r6 == 0) goto L87
            r6.add(r5)
        L87:
            r5 = r4
        L88:
            if (r6 == 0) goto L8d
            r6.add(r7)
        L8d:
            androidx.compose.ui.Modifier$Node r7 = r7.getChild$ui_release()
            goto L68
        L92:
            if (r9 != r8) goto L95
            goto L45
        L95:
            androidx.compose.ui.Modifier$Node r5 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r6)
            goto L45
        L9a:
            androidx.compose.ui.Modifier$Node r1 = r1.getChild$ui_release()
            goto L39
        L9f:
            return r2
    }

    /* renamed from: toParentPosition-8S9VItk  reason: not valid java name */
    public long m5402toParentPosition8S9VItk(long r3, boolean r5) {
            r2 = this;
            androidx.compose.ui.node.OwnedLayer r0 = r2.layer
            if (r0 == 0) goto L9
            r1 = 0
            long r3 = r0.mo5459mapOffset8S9VItk(r3, r1)
        L9:
            if (r5 != 0) goto L12
            boolean r5 = r2.isPlacedUnderMotionFrameOfReference()
            if (r5 == 0) goto L12
            goto L1a
        L12:
            long r0 = r2.mo5353getPositionnOccac()
            long r3 = androidx.compose.ui.unit.IntOffsetKt.m6441plusNvtHpc(r3, r0)
        L1a:
            return r3
    }

    public final androidx.compose.ui.geometry.Rect touchBoundsInRoot() {
            r6 = this;
            boolean r0 = r6.isAttached()
            if (r0 != 0) goto Ld
            androidx.compose.ui.geometry.Rect$Companion r0 = androidx.compose.ui.geometry.Rect.Companion
            androidx.compose.ui.geometry.Rect r0 = r0.getZero()
            return r0
        Ld:
            r0 = r6
            androidx.compose.ui.layout.LayoutCoordinates r0 = (androidx.compose.ui.layout.LayoutCoordinates) r0
            androidx.compose.ui.layout.LayoutCoordinates r0 = androidx.compose.ui.layout.LayoutCoordinatesKt.findRootCoordinates(r0)
            androidx.compose.ui.geometry.MutableRect r1 = r6.getRectCache()
            long r2 = r6.m5395getMinimumTouchTargetSizeNHjbRc()
            long r2 = r6.m5391calculateMinimumTouchTargetPaddingE7KxVPU(r2)
            float r4 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r2)
            float r4 = -r4
            r1.setLeft(r4)
            float r4 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r2)
            float r4 = -r4
            r1.setTop(r4)
            int r4 = r6.getMeasuredWidth()
            float r4 = (float) r4
            float r5 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r2)
            float r4 = r4 + r5
            r1.setRight(r4)
            int r4 = r6.getMeasuredHeight()
            float r4 = (float) r4
            float r2 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r2)
            float r4 = r4 + r2
            r1.setBottom(r4)
            r2 = r6
        L4b:
            if (r2 == r0) goto L65
            r3 = 0
            r4 = 1
            r2.rectInParent$ui_release(r1, r3, r4)
            boolean r3 = r1.isEmpty()
            if (r3 == 0) goto L5f
            androidx.compose.ui.geometry.Rect$Companion r0 = androidx.compose.ui.geometry.Rect.Companion
            androidx.compose.ui.geometry.Rect r0 = r0.getZero()
            return r0
        L5f:
            androidx.compose.ui.node.NodeCoordinator r2 = r2.wrappedBy
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            goto L4b
        L65:
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.geometry.MutableRectKt.toRect(r1)
            return r0
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: transformFrom-EL8BTi8 */
    public void mo5190transformFromEL8BTi8(androidx.compose.ui.layout.LayoutCoordinates r2, float[] r3) {
            r1 = this;
            androidx.compose.ui.node.NodeCoordinator r2 = r1.toCoordinator(r2)
            r2.onCoordinatesUsed$ui_release()
            androidx.compose.ui.node.NodeCoordinator r0 = r1.findCommonAncestor$ui_release(r2)
            androidx.compose.ui.graphics.Matrix.m4080resetimpl(r3)
            r2.m5390transformToAncestorEL8BTi8(r0, r3)
            r1.m5389transformFromAncestorEL8BTi8(r0, r3)
            return
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: transformToScreen-58bKbWc */
    public void mo5191transformToScreen58bKbWc(float[] r3) {
            r2 = this;
            androidx.compose.ui.node.LayoutNode r0 = r2.getLayoutNode()
            androidx.compose.ui.node.Owner r0 = androidx.compose.ui.node.LayoutNodeKt.requireOwner(r0)
            r1 = r2
            androidx.compose.ui.layout.LayoutCoordinates r1 = (androidx.compose.ui.layout.LayoutCoordinates) r1
            androidx.compose.ui.layout.LayoutCoordinates r1 = androidx.compose.ui.layout.LayoutCoordinatesKt.findRootCoordinates(r1)
            androidx.compose.ui.node.NodeCoordinator r1 = r2.toCoordinator(r1)
            r2.m5390transformToAncestorEL8BTi8(r1, r3)
            r0.mo5127localToScreen58bKbWc(r3)
            return
    }

    public final void updateLayerBlock(kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> r12, boolean r13) {
            r11 = this;
            r0 = 0
            r1 = 1
            if (r12 == 0) goto Lb
            androidx.compose.ui.graphics.layer.GraphicsLayer r2 = r11.explicitLayer
            if (r2 != 0) goto L9
            goto Lb
        L9:
            r2 = r0
            goto Lc
        Lb:
            r2 = r1
        Lc:
            if (r2 != 0) goto L13
            java.lang.String r2 = "layerBlock can't be provided when explicitLayer is provided"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalArgumentException(r2)
        L13:
            androidx.compose.ui.node.LayoutNode r2 = r11.getLayoutNode()
            if (r13 != 0) goto L34
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> r13 = r11.layerBlock
            if (r13 != r12) goto L34
            androidx.compose.ui.unit.Density r13 = r11.layerDensity
            androidx.compose.ui.unit.Density r3 = r2.getDensity()
            boolean r13 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r3)
            if (r13 == 0) goto L34
            androidx.compose.ui.unit.LayoutDirection r13 = r11.layerLayoutDirection
            androidx.compose.ui.unit.LayoutDirection r3 = r2.getLayoutDirection()
            if (r13 == r3) goto L32
            goto L34
        L32:
            r13 = r0
            goto L35
        L34:
            r13 = r1
        L35:
            androidx.compose.ui.unit.Density r3 = r2.getDensity()
            r11.layerDensity = r3
            androidx.compose.ui.unit.LayoutDirection r3 = r2.getLayoutDirection()
            r11.layerLayoutDirection = r3
            boolean r3 = r2.isAttached()
            r4 = 0
            if (r3 == 0) goto L81
            if (r12 == 0) goto L81
            r11.layerBlock = r12
            androidx.compose.ui.node.OwnedLayer r12 = r11.layer
            if (r12 != 0) goto L7b
            androidx.compose.ui.node.Owner r5 = androidx.compose.ui.node.LayoutNodeKt.requireOwner(r2)
            kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.Canvas, androidx.compose.ui.graphics.layer.GraphicsLayer, kotlin.Unit> r6 = r11.drawBlock
            kotlin.jvm.functions.Function0<kotlin.Unit> r7 = r11.invalidateParentLayer
            r9 = 4
            r10 = 0
            r8 = 0
            androidx.compose.ui.node.OwnedLayer r12 = androidx.compose.ui.node.Owner.createLayer$default(r5, r6, r7, r8, r9, r10)
            long r5 = r11.m5234getMeasuredSizeYbymL2g()
            r12.mo5461resizeozmzZPI(r5)
            long r5 = r11.mo5353getPositionnOccac()
            r12.mo5460movegyyYBs(r5)
            r11.layer = r12
            updateLayerParameters$default(r11, r0, r1, r4)
            r2.setInnerLayerCoordinatorIsDirty$ui_release(r1)
            kotlin.jvm.functions.Function0<kotlin.Unit> r12 = r11.invalidateParentLayer
            r12.invoke()
            goto La5
        L7b:
            if (r13 == 0) goto La5
            updateLayerParameters$default(r11, r0, r1, r4)
            goto La5
        L81:
            r11.layerBlock = r4
            androidx.compose.ui.node.OwnedLayer r12 = r11.layer
            if (r12 == 0) goto La1
            r12.destroy()
            r2.setInnerLayerCoordinatorIsDirty$ui_release(r1)
            kotlin.jvm.functions.Function0<kotlin.Unit> r12 = r11.invalidateParentLayer
            r12.invoke()
            boolean r12 = r11.isAttached()
            if (r12 == 0) goto La1
            androidx.compose.ui.node.Owner r12 = r2.getOwner$ui_release()
            if (r12 == 0) goto La1
            r12.onLayoutChange(r2)
        La1:
            r11.layer = r4
            r11.lastLayerDrawingWasSkipped = r0
        La5:
            return
    }

    public final void visitNodes(int r3, boolean r4, kotlin.jvm.functions.Function1<? super androidx.compose.ui.Modifier.Node, kotlin.Unit> r5) {
            r2 = this;
            androidx.compose.ui.Modifier$Node r0 = r2.getTail()
            if (r4 == 0) goto L7
            goto Le
        L7:
            androidx.compose.ui.Modifier$Node r0 = r0.getParent$ui_release()
            if (r0 != 0) goto Le
            return
        Le:
            androidx.compose.ui.Modifier$Node r4 = access$headNode(r2, r4)
        L12:
            if (r4 == 0) goto L2d
            int r1 = r4.getAggregateChildKindSet$ui_release()
            r1 = r1 & r3
            if (r1 != 0) goto L1c
            return
        L1c:
            int r1 = r4.getKindSet$ui_release()
            r1 = r1 & r3
            if (r1 == 0) goto L26
            r5.invoke(r4)
        L26:
            if (r4 == r0) goto L2d
            androidx.compose.ui.Modifier$Node r4 = r4.getChild$ui_release()
            goto L12
        L2d:
            return
    }

    /* renamed from: visitNodes-aLcG6gQ  reason: not valid java name */
    public final /* synthetic */ <T> void m5403visitNodesaLcG6gQ(int r11, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r12) {
            r10 = this;
            boolean r0 = androidx.compose.ui.node.NodeKindKt.m5419getIncludeSelfInTraversalH91voCI(r11)
            androidx.compose.ui.Modifier$Node r1 = r10.getTail()
            if (r0 == 0) goto Lb
            goto L13
        Lb:
            androidx.compose.ui.Modifier$Node r1 = r1.getParent$ui_release()
            if (r1 != 0) goto L13
            goto La6
        L13:
            androidx.compose.ui.Modifier$Node r0 = access$headNode(r10, r0)
        L17:
            if (r0 == 0) goto La6
            int r2 = r0.getAggregateChildKindSet$ui_release()
            r2 = r2 & r11
            if (r2 == 0) goto La6
            int r2 = r0.getKindSet$ui_release()
            r2 = r2 & r11
            if (r2 == 0) goto L9e
            r2 = r0
            androidx.compose.ui.Modifier$Node r2 = (androidx.compose.ui.Modifier.Node) r2
            r2 = 0
            r3 = r0
            r4 = r2
        L2d:
            if (r3 == 0) goto L9e
            r5 = 3
            java.lang.String r6 = "T"
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r5, r6)
            boolean r5 = r3 instanceof java.lang.Object
            if (r5 == 0) goto L3d
            r12.invoke(r3)
            goto L96
        L3d:
            r5 = r3
            androidx.compose.ui.Modifier$Node r5 = (androidx.compose.ui.Modifier.Node) r5
            int r5 = r3.getKindSet$ui_release()
            r5 = r5 & r11
            if (r5 == 0) goto L96
            boolean r5 = r3 instanceof androidx.compose.ui.node.DelegatingNode
            if (r5 == 0) goto L96
            r5 = r3
            androidx.compose.ui.node.DelegatingNode r5 = (androidx.compose.ui.node.DelegatingNode) r5
            androidx.compose.ui.Modifier$Node r5 = r5.getDelegate$ui_release()
            r6 = 0
            r7 = r6
        L54:
            r8 = 1
            if (r5 == 0) goto L93
            r9 = r5
            androidx.compose.ui.Modifier$Node r9 = (androidx.compose.ui.Modifier.Node) r9
            int r9 = r5.getKindSet$ui_release()
            r9 = r9 & r11
            if (r9 == 0) goto L8e
            int r7 = r7 + 1
            if (r7 != r8) goto L67
            r3 = r5
            goto L8e
        L67:
            r8 = r4
            androidx.compose.runtime.collection.MutableVector r8 = (androidx.compose.runtime.collection.MutableVector) r8
            if (r4 != 0) goto L78
            androidx.compose.runtime.collection.MutableVector r4 = new androidx.compose.runtime.collection.MutableVector
            r8 = 16
            androidx.compose.ui.Modifier$Node[] r8 = new androidx.compose.ui.Modifier.Node[r8]
            r4.<init>(r8, r6)
            r8 = r4
            androidx.compose.runtime.collection.MutableVector r8 = (androidx.compose.runtime.collection.MutableVector) r8
        L78:
            r8 = r3
            androidx.compose.ui.Modifier$Node r8 = (androidx.compose.ui.Modifier.Node) r8
            if (r3 == 0) goto L86
            r8 = r4
            androidx.compose.runtime.collection.MutableVector r8 = (androidx.compose.runtime.collection.MutableVector) r8
            if (r4 == 0) goto L85
            r4.add(r3)
        L85:
            r3 = r2
        L86:
            r8 = r4
            androidx.compose.runtime.collection.MutableVector r8 = (androidx.compose.runtime.collection.MutableVector) r8
            if (r4 == 0) goto L8e
            r4.add(r5)
        L8e:
            androidx.compose.ui.Modifier$Node r5 = r5.getChild$ui_release()
            goto L54
        L93:
            if (r7 != r8) goto L96
            goto L2d
        L96:
            r3 = r4
            androidx.compose.runtime.collection.MutableVector r3 = (androidx.compose.runtime.collection.MutableVector) r3
            androidx.compose.ui.Modifier$Node r3 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r4)
            goto L2d
        L9e:
            if (r0 == r1) goto La6
            androidx.compose.ui.Modifier$Node r0 = r0.getChild$ui_release()
            goto L17
        La6:
            return
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: windowToLocal-MK-Hz9U */
    public long mo5192windowToLocalMKHz9U(long r4) {
            r3 = this;
            boolean r0 = r3.isAttached()
            if (r0 != 0) goto Lb
            java.lang.String r0 = "LayoutCoordinate operations are only valid when isAttached is true"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        Lb:
            r0 = r3
            androidx.compose.ui.layout.LayoutCoordinates r0 = (androidx.compose.ui.layout.LayoutCoordinates) r0
            androidx.compose.ui.layout.LayoutCoordinates r0 = androidx.compose.ui.layout.LayoutCoordinatesKt.findRootCoordinates(r0)
            androidx.compose.ui.node.LayoutNode r1 = r3.getLayoutNode()
            androidx.compose.ui.node.Owner r1 = androidx.compose.ui.node.LayoutNodeKt.requireOwner(r1)
            long r4 = r1.mo5463calculateLocalPositionMKHz9U(r4)
            long r1 = androidx.compose.ui.layout.LayoutCoordinatesKt.positionInRoot(r0)
            long r4 = androidx.compose.ui.geometry.Offset.m3603minusMKHz9U(r4, r1)
            long r4 = r3.mo5184localPositionOfR5De75A(r0, r4)
            return r4
    }

    protected final void withPositionTranslation(androidx.compose.ui.graphics.Canvas r4, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.Canvas, kotlin.Unit> r5) {
            r3 = this;
            long r0 = r3.mo5353getPositionnOccac()
            int r0 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r0)
            float r0 = (float) r0
            long r1 = r3.mo5353getPositionnOccac()
            int r1 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r1)
            float r1 = (float) r1
            r4.translate(r0, r1)
            r5.invoke(r4)
            float r5 = -r0
            float r0 = -r1
            r4.translate(r5, r0)
            return
    }

    /* renamed from: withinLayerBounds-k-4lQ0M  reason: not valid java name */
    protected final boolean m5404withinLayerBoundsk4lQ0M(long r4) {
            r3 = this;
            boolean r0 = androidx.compose.ui.geometry.OffsetKt.m3616isFinitek4lQ0M(r4)
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            androidx.compose.ui.node.OwnedLayer r0 = r3.layer
            if (r0 == 0) goto L16
            boolean r2 = r3.isClipping
            if (r2 == 0) goto L16
            boolean r4 = r0.mo5458isInLayerk4lQ0M(r4)
            if (r4 == 0) goto L17
        L16:
            r1 = 1
        L17:
            return r1
    }
}
