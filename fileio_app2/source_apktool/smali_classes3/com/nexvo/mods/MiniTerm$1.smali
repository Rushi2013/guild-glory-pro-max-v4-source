.class Lcom/nexvo/mods/MiniTerm$1;
.super Ljava/lang/Object;
.source "MiniTerm.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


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

    .line 92
    iput-object p1, p0, Lcom/nexvo/mods/MiniTerm$1;->val$ctx:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 0

    .line 94
    iget-object p1, p0, Lcom/nexvo/mods/MiniTerm$1;->val$ctx:Landroid/content/Context;

    invoke-static {p1}, Lcom/nexvo/mods/MiniTerm;->hide(Landroid/content/Context;)V

    return-void
.end method
