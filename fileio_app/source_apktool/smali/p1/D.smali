.class public final synthetic Lp1/D;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;

.field public final synthetic b:Z

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;ZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lp1/D;->a:Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;

    iput-boolean p2, p0, Lp1/D;->b:Z

    iput-boolean p3, p0, Lp1/D;->c:Z

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-boolean v0, p0, Lp1/D;->c:Z

    iget-object v1, p0, Lp1/D;->a:Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;

    iget-boolean v2, p0, Lp1/D;->b:Z

    invoke-static {v1, v2, v0}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->c(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;ZZ)Lp1/H;

    move-result-object v0

    return-object v0
.end method
