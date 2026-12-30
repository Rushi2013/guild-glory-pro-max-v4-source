.class public final Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
.super Ljava/lang/Object;
.source "ManifestEditor.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/softworks/ytlite/patcher/ManifestEditor;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Attr"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u000e\n\u0002\u0010\u000b\n\u0002\u0008\u0002\u0018\u00002\u00020\u0001B1\u0012\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\u0002\u0010\tJ\u001a\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00032\n\u0008\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\n\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000c\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000f\u0010\u000eR\u001c\u0010\u0008\u001a\u0004\u0018\u00010\u0001X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0010\u0010\u0011\"\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0017"
    }
    d2 = {
        "Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;",
        "",
        "ns",
        "",
        "name",
        "resourceId",
        "",
        "type",
        "value",
        "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/Object;)V",
        "getName",
        "()Ljava/lang/String;",
        "getNs",
        "getResourceId",
        "()I",
        "getType",
        "getValue",
        "()Ljava/lang/Object;",
        "setValue",
        "(Ljava/lang/Object;)V",
        "isName",
        "",
        "n",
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
.field private final name:Ljava/lang/String;

.field private final ns:Ljava/lang/String;

.field private final resourceId:I

.field private final type:I

.field private value:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;IILjava/lang/Object;)V
    .locals 2
    .param p1, "ns"    # Ljava/lang/String;
    .param p2, "name"    # Ljava/lang/String;
    .param p3, "resourceId"    # I
    .param p4, "type"    # I
    .param p5, "value"    # Ljava/lang/Object;

    const/4 v0, 0x4

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 45
    iput-object p1, p0, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;->ns:Ljava/lang/String;

    iput-object p2, p0, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;->name:Ljava/lang/String;

    iput p3, p0, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;->resourceId:I

    .line 46
    iput p4, p0, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;->type:I

    iput-object p5, p0, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;->value:Ljava/lang/Object;

    .line 44
    return-void

    :array_0
    .array-data 1
        -0x49t
        -0x6bt
        0x4at
        -0x3ft
    .end array-data

    :array_1
    .array-data 1
        -0x27t
        -0xct
        0x27t
        -0x5ct
        -0x33t
        -0x61t
        -0x78t
        -0x31t
    .end array-data
.end method

.method public static synthetic isName$default(Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Z
    .locals 0

    .line 48
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;->isName(Ljava/lang/String;Ljava/lang/String;)Z

    move-result p0

    return p0
.end method


# virtual methods
.method public final getName()Ljava/lang/String;
    .locals 1

    .line 45
    iget-object v0, p0, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;->name:Ljava/lang/String;

    return-object v0
.end method

.method public final getNs()Ljava/lang/String;
    .locals 1

    .line 45
    iget-object v0, p0, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;->ns:Ljava/lang/String;

    return-object v0
.end method

.method public final getResourceId()I
    .locals 1

    .line 45
    iget v0, p0, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;->resourceId:I

    return v0
.end method

.method public final getType()I
    .locals 1

    .line 46
    iget v0, p0, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;->type:I

    return v0
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 1

    .line 46
    iget-object v0, p0, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;->value:Ljava/lang/Object;

    return-object v0
.end method

.method public final isName(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 4
    .param p1, "n"    # Ljava/lang/String;
    .param p2, "ns"    # Ljava/lang/String;

    const/4 v0, 0x1

    new-array v1, v0, [B

    const/16 v2, 0x64

    const/4 v3, 0x0

    aput-byte v2, v1, v3

    const/16 v2, 0x8

    new-array v2, v2, [B

    fill-array-data v2, :array_0

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    iget-object v1, p0, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;->name:Ljava/lang/String;

    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    if-eqz p2, :cond_0

    iget-object v1, p0, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;->ns:Ljava/lang/String;

    invoke-static {v1, p2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    :cond_0
    goto :goto_0

    :cond_1
    move v0, v3

    :goto_0
    return v0

    nop

    :array_0
    .array-data 1
        0xat
        -0x63t
        0x6t
        0x52t
        0x3at
        -0x72t
        0x55t
        0x18t
    .end array-data
.end method

.method public final setValue(Ljava/lang/Object;)V
    .locals 0
    .param p1, "<set-?>"    # Ljava/lang/Object;

    .line 46
    iput-object p1, p0, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;->value:Ljava/lang/Object;

    return-void
.end method
