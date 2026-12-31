.class final Lcom/nexvo/mods/ToastUtil$1;
.super Ljava/lang/Object;
.source "ToastUtil.kt"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic val$text:Ljava/lang/String;


# direct methods
.method constructor <init>(Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/nexvo/mods/ToastUtil$1;->val$text:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    sget-object v0, Lcom/nexvo/mods/MainActivity;->appCtx:Landroid/content/Context;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lcom/nexvo/mods/ToastUtil$1;->val$text:Ljava/lang/String;

    check-cast v1, Ljava/lang/CharSequence;

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    :cond_0
    return-void
.end method
