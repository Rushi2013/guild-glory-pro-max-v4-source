.class Lcom/nexvo/mods/MiniTerm$4;
.super Ljava/lang/Object;
.source "MiniTerm.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/nexvo/mods/MiniTerm;->show(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$ctx:Landroid/content/Context;


# direct methods
.method constructor <init>(Landroid/content/Context;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 160
    iput-object p1, p0, Lcom/nexvo/mods/MiniTerm$4;->val$ctx:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    .line 162
    :goto_0
    invoke-static {}, Lcom/nexvo/mods/MiniTerm;->access$100()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 164
    :try_start_0
    invoke-static {}, Lcom/nexvo/mods/MiniTerm;->access$200()Ljava/lang/String;

    move-result-object v0

    .line 165
    invoke-static {}, Lcom/nexvo/mods/MiniTerm;->access$100()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_1

    .line 166
    :cond_0
    invoke-static {v0}, Lcom/nexvo/mods/MiniTerm;->access$300(Ljava/lang/String;)I

    move-result v1

    .line 167
    iget-object v2, p0, Lcom/nexvo/mods/MiniTerm$4;->val$ctx:Landroid/content/Context;

    invoke-static {v2}, Lcom/nexvo/mods/MiniTerm;->access$400(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v2

    .line 168
    invoke-static {}, Lcom/nexvo/mods/MiniTerm;->access$700()Landroid/os/Handler;

    move-result-object v3

    new-instance v4, Lcom/nexvo/mods/MiniTerm$4$1;

    invoke-direct {v4, p0, v0, v2, v1}, Lcom/nexvo/mods/MiniTerm$4$1;-><init>(Lcom/nexvo/mods/MiniTerm$4;Ljava/lang/String;Ljava/lang/String;I)V

    invoke-virtual {v3, v4}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    const-wide/16 v0, 0x3e8

    .line 176
    :try_start_1
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    :catch_0
    :cond_1
    :goto_1
    return-void
.end method
