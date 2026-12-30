.class public final Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;
.super Ljava/lang/Object;
.source "ManifestEditor.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/softworks/ytlite/patcher/ManifestEditor;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Parsed"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002R-\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u0006\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0007\u0010\u0008R-\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\nj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b`\u000c\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0011\u0010\u0012\"\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0015"
    }
    d2 = {
        "Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;",
        "",
        "()V",
        "namespaces",
        "Ljava/util/LinkedHashMap;",
        "",
        "Lkotlin/collections/LinkedHashMap;",
        "getNamespaces",
        "()Ljava/util/LinkedHashMap;",
        "resIdsByName",
        "Ljava/util/HashMap;",
        "",
        "Lkotlin/collections/HashMap;",
        "getResIdsByName",
        "()Ljava/util/HashMap;",
        "root",
        "Lcom/softworks/ytlite/patcher/ManifestEditor$Node;",
        "getRoot",
        "()Lcom/softworks/ytlite/patcher/ManifestEditor$Node;",
        "setRoot",
        "(Lcom/softworks/ytlite/patcher/ManifestEditor$Node;)V",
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
.field private final namespaces:Ljava/util/LinkedHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedHashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final resIdsByName:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private root:Lcom/softworks/ytlite/patcher/ManifestEditor$Node;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 69
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 71
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;->namespaces:Ljava/util/LinkedHashMap;

    .line 75
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;->resIdsByName:Ljava/util/HashMap;

    .line 69
    return-void
.end method


# virtual methods
.method public final getNamespaces()Ljava/util/LinkedHashMap;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/LinkedHashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 71
    iget-object v0, p0, Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;->namespaces:Ljava/util/LinkedHashMap;

    return-object v0
.end method

.method public final getResIdsByName()Ljava/util/HashMap;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 75
    iget-object v0, p0, Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;->resIdsByName:Ljava/util/HashMap;

    return-object v0
.end method

.method public final getRoot()Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .locals 1

    .line 70
    iget-object v0, p0, Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;->root:Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    return-object v0
.end method

.method public final setRoot(Lcom/softworks/ytlite/patcher/ManifestEditor$Node;)V
    .locals 0
    .param p1, "<set-?>"    # Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    .line 70
    iput-object p1, p0, Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;->root:Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    return-void
.end method
