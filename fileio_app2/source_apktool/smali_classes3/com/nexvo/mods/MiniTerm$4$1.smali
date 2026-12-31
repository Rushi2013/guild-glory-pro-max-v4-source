.class Lcom/nexvo/mods/MiniTerm$4$1;
.super Ljava/lang/Object;
.source "MiniTerm.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/nexvo/mods/MiniTerm$4;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/nexvo/mods/MiniTerm$4;

.field final synthetic val$cnt:I

.field final synthetic val$logs:Ljava/lang/String;

.field final synthetic val$stats:Ljava/lang/String;


# direct methods
.method constructor <init>(Lcom/nexvo/mods/MiniTerm$4;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 168
    iput-object p1, p0, Lcom/nexvo/mods/MiniTerm$4$1;->this$0:Lcom/nexvo/mods/MiniTerm$4;

    iput-object p2, p0, Lcom/nexvo/mods/MiniTerm$4$1;->val$logs:Ljava/lang/String;

    iput-object p3, p0, Lcom/nexvo/mods/MiniTerm$4$1;->val$stats:Ljava/lang/String;

    iput p4, p0, Lcom/nexvo/mods/MiniTerm$4$1;->val$cnt:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 170
    invoke-static {}, Lcom/nexvo/mods/MiniTerm;->access$100()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 171
    :cond_0
    invoke-static {}, Lcom/nexvo/mods/MiniTerm;->access$500()Landroid/widget/TextView;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/nexvo/mods/MiniTerm$4$1;->val$logs:Ljava/lang/String;

    if-eqz v0, :cond_1

    invoke-static {}, Lcom/nexvo/mods/MiniTerm;->access$500()Landroid/widget/TextView;

    move-result-object v0

    iget-object v1, p0, Lcom/nexvo/mods/MiniTerm$4$1;->val$logs:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 172
    :cond_1
    invoke-static {}, Lcom/nexvo/mods/MiniTerm;->access$600()Landroid/widget/TextView;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-static {}, Lcom/nexvo/mods/MiniTerm;->access$600()Landroid/widget/TextView;

    move-result-object v0

    iget-object v1, p0, Lcom/nexvo/mods/MiniTerm$4$1;->val$stats:Ljava/lang/String;

    if-eqz v1, :cond_2

    goto :goto_0

    :cond_2
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Matches: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v2, p0, Lcom/nexvo/mods/MiniTerm$4$1;->val$cnt:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    :goto_0
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_3
    return-void
.end method
