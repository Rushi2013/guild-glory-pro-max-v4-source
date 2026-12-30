.class public final synthetic Lp1/E;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;

.field public final synthetic e:Z


# direct methods
.method public synthetic constructor <init>(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lp1/E;->d:Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;

    iput-boolean p2, p0, Lp1/E;->e:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lp1/E;->d:Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;

    iget-boolean v1, p0, Lp1/E;->e:Z

    invoke-static {v0, v1}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->h(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;Z)V

    return-void
.end method
