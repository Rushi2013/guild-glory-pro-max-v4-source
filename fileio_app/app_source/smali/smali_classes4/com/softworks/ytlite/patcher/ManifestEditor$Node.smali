.class public final Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
.super Ljava/lang/Object;
.source "ManifestEditor.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/softworks/ytlite/patcher/ManifestEditor;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Node"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nManifestEditor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ManifestEditor.kt\ncom/softworks/ytlite/patcher/ManifestEditor$Node\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,681:1\n288#2,2:682\n288#2,2:684\n*S KotlinDebug\n*F\n+ 1 ManifestEditor.kt\ncom/softworks/ytlite/patcher/ManifestEditor$Node\n*L\n57#1:682,2\n58#1:684,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0008\r\u0018\u00002\u00020\u0001B7\u0012\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0008\u0002\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\u0008\u0002\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u0006\u00a2\u0006\u0002\u0010\tJ\u0018\u0010\u0010\u001a\u00020\u00002\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0003J\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0012\u001a\u00020\u00032\n\u0008\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0012\u001a\u00020\u0003R\u0017\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\n\u0010\u000bR\u0017\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u0006\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000c\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\r\u0010\u000eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000f\u0010\u000e\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/softworks/ytlite/patcher/ManifestEditor$Node;",
        "",
        "ns",
        "",
        "name",
        "attrs",
        "",
        "Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;",
        "children",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V",
        "getAttrs",
        "()Ljava/util/List;",
        "getChildren",
        "getName",
        "()Ljava/lang/String;",
        "getNs",
        "addChild",
        "attr",
        "n",
        "child",
        "app_debug"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final attrs:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;",
            ">;"
        }
    .end annotation
.end field

.field private final children:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/softworks/ytlite/patcher/ManifestEditor$Node;",
            ">;"
        }
    .end annotation
.end field

.field private final name:Ljava/lang/String;

.field private final ns:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V
    .locals 3
    .param p1, "ns"    # Ljava/lang/String;
    .param p2, "name"    # Ljava/lang/String;
    .param p3, "attrs"    # Ljava/util/List;
    .param p4, "children"    # Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;",
            ">;",
            "Ljava/util/List<",
            "Lcom/softworks/ytlite/patcher/ManifestEditor$Node;",
            ">;)V"
        }
    .end annotation

    const/4 v0, 0x4

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x5

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v2, v1, [B

    fill-array-data v2, :array_3

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    new-array v0, v1, [B

    fill-array-data v0, :array_4

    new-array v1, v1, [B

    fill-array-data v1, :array_5

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 53
    iput-object p1, p0, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->ns:Ljava/lang/String;

    iput-object p2, p0, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->name:Ljava/lang/String;

    .line 54
    iput-object p3, p0, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->attrs:Ljava/util/List;

    .line 55
    iput-object p4, p0, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->children:Ljava/util/List;

    .line 52
    return-void

    nop

    :array_0
    .array-data 1
        -0x27t
        -0x35t
        0x21t
        -0x64t
    .end array-data

    :array_1
    .array-data 1
        -0x49t
        -0x56t
        0x4ct
        -0x7t
        0x47t
        -0x6at
        -0x4t
        -0x7ft
    .end array-data

    :array_2
    .array-data 1
        0x63t
        -0x3dt
        -0x6et
        -0x41t
        -0x7dt
    .end array-data

    nop

    :array_3
    .array-data 1
        0x2t
        -0x49t
        -0x1at
        -0x33t
        -0x10t
        0x25t
        -0x4t
        -0x2bt
    .end array-data

    :array_4
    .array-data 1
        0x3bt
        -0x79t
        -0x12t
        0x5dt
        -0x49t
        -0x36t
        -0x16t
        -0x18t
    .end array-data

    :array_5
    .array-data 1
        0x58t
        -0x11t
        -0x79t
        0x31t
        -0x2dt
        -0x48t
        -0x71t
        -0x7at
    .end array-data
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 52
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_0

    .line 54
    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    check-cast p3, Ljava/util/List;

    .line 52
    :cond_0
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_1

    .line 55
    new-instance p4, Ljava/util/ArrayList;

    invoke-direct {p4}, Ljava/util/ArrayList;-><init>()V

    check-cast p4, Ljava/util/List;

    .line 52
    :cond_1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V

    .line 64
    return-void
.end method

.method public static synthetic attr$default(Lcom/softworks/ytlite/patcher/ManifestEditor$Node;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
    .locals 0

    .line 57
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->attr(Ljava/lang/String;Ljava/lang/String;)Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final addChild(Ljava/lang/String;Ljava/lang/String;)Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .locals 8
    .param p1, "ns"    # Ljava/lang/String;
    .param p2, "name"    # Ljava/lang/String;

    const/4 v0, 0x4

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    new-instance v0, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v6, 0xc

    const/4 v7, 0x0

    move-object v1, v0

    move-object v2, p1

    move-object v3, p2

    invoke-direct/range {v1 .. v7}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 61
    .local v0, "c":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    iget-object v1, p0, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->children:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 62
    return-object v0

    nop

    :array_0
    .array-data 1
        -0x47t
        0x23t
        0x41t
        0x31t
    .end array-data

    :array_1
    .array-data 1
        -0x29t
        0x42t
        0x2ct
        0x54t
        -0x62t
        -0xat
        0x3at
        0x71t
    .end array-data
.end method

.method public final attr(Ljava/lang/String;Ljava/lang/String;)Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
    .locals 6
    .param p1, "n"    # Ljava/lang/String;
    .param p2, "ns"    # Ljava/lang/String;

    const/4 v0, 0x1

    new-array v0, v0, [B

    const/4 v1, 0x0

    const/16 v2, 0x5d

    aput-byte v2, v0, v1

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_0

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    iget-object v0, p0, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->attrs:Ljava/util/List;

    check-cast v0, Ljava/lang/Iterable;

    .local v0, "$this$firstOrNull$iv":Ljava/lang/Iterable;
    const/4 v1, 0x0

    .line 682
    .local v1, "$i$f$firstOrNull":I
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    .local v3, "element$iv":Ljava/lang/Object;
    move-object v4, v3

    check-cast v4, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;

    .local v4, "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
    const/4 v5, 0x0

    .line 57
    .local v5, "$i$a$-firstOrNull-ManifestEditor$Node$attr$1":I
    invoke-virtual {v4, p1, p2}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;->isName(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v4

    .line 682
    .end local v4    # "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
    .end local v5    # "$i$a$-firstOrNull-ManifestEditor$Node$attr$1":I
    if-eqz v4, :cond_0

    goto :goto_0

    .line 683
    .end local v3    # "element$iv":Ljava/lang/Object;
    :cond_1
    const/4 v3, 0x0

    .end local v0    # "$this$firstOrNull$iv":Ljava/lang/Iterable;
    .end local v1    # "$i$f$firstOrNull":I
    :goto_0
    check-cast v3, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;

    .line 57
    return-object v3

    :array_0
    .array-data 1
        0x33t
        -0x28t
        0x6at
        0x3t
        -0x75t
        -0x8t
        -0x60t
        -0x3ft
    .end array-data
.end method

.method public final child(Ljava/lang/String;)Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .locals 7
    .param p1, "n"    # Ljava/lang/String;

    const/4 v0, 0x1

    new-array v0, v0, [B

    const/4 v1, 0x0

    const/16 v2, 0x51

    aput-byte v2, v0, v1

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_0

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    iget-object v0, p0, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->children:Ljava/util/List;

    check-cast v0, Ljava/lang/Iterable;

    .local v0, "$this$firstOrNull$iv":Ljava/lang/Iterable;
    const/4 v1, 0x0

    .line 684
    .local v1, "$i$f$firstOrNull":I
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    .local v3, "element$iv":Ljava/lang/Object;
    move-object v4, v3

    check-cast v4, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    .local v4, "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    const/4 v5, 0x0

    .line 58
    .local v5, "$i$a$-firstOrNull-ManifestEditor$Node$child$1":I
    iget-object v6, v4, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->name:Ljava/lang/String;

    invoke-static {v6, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    .line 684
    .end local v4    # "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v5    # "$i$a$-firstOrNull-ManifestEditor$Node$child$1":I
    if-eqz v4, :cond_0

    goto :goto_0

    .line 685
    .end local v3    # "element$iv":Ljava/lang/Object;
    :cond_1
    const/4 v3, 0x0

    .end local v0    # "$this$firstOrNull$iv":Ljava/lang/Iterable;
    .end local v1    # "$i$f$firstOrNull":I
    :goto_0
    check-cast v3, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    .line 58
    return-object v3

    :array_0
    .array-data 1
        0x3ft
        -0x76t
        -0x6t
        -0x23t
        -0x25t
        -0x1dt
        0x72t
        -0x4et
    .end array-data
.end method

.method public final getAttrs()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;",
            ">;"
        }
    .end annotation

    .line 54
    iget-object v0, p0, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->attrs:Ljava/util/List;

    return-object v0
.end method

.method public final getChildren()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/softworks/ytlite/patcher/ManifestEditor$Node;",
            ">;"
        }
    .end annotation

    .line 55
    iget-object v0, p0, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->children:Ljava/util/List;

    return-object v0
.end method

.method public final getName()Ljava/lang/String;
    .locals 1

    .line 53
    iget-object v0, p0, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->name:Ljava/lang/String;

    return-object v0
.end method

.method public final getNs()Ljava/lang/String;
    .locals 1

    .line 53
    iget-object v0, p0, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->ns:Ljava/lang/String;

    return-object v0
.end method
