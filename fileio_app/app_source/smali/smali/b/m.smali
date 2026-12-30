.class public final synthetic Lb/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/io/Serializable;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/io/Serializable;I)V
    .locals 0

    .line 1
    iput p4, p0, Lb/m;->d:I

    iput-object p1, p0, Lb/m;->f:Ljava/lang/Object;

    iput p2, p0, Lb/m;->e:I

    iput-object p3, p0, Lb/m;->g:Ljava/io/Serializable;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget v0, p0, Lb/m;->d:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lb/m;->f:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lj1/a;

    .line 9
    .line 10
    iget-object v0, v0, Lj1/a;->b:Lj1/d;

    .line 11
    .line 12
    iget v1, p0, Lb/m;->e:I

    .line 13
    .line 14
    iget-object v2, p0, Lb/m;->g:Ljava/io/Serializable;

    .line 15
    .line 16
    invoke-interface {v0, v1, v2}, Lj1/d;->c(ILjava/io/Serializable;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :pswitch_0
    const-string v0, "this$0"

    .line 21
    .line 22
    iget-object v1, p0, Lb/m;->f:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v1, Lb/n;

    .line 25
    .line 26
    invoke-static {v1, v0}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const-string v0, "$e"

    .line 30
    .line 31
    iget-object v2, p0, Lb/m;->g:Ljava/io/Serializable;

    .line 32
    .line 33
    check-cast v2, Landroid/content/IntentSender$SendIntentException;

    .line 34
    .line 35
    invoke-static {v2, v0}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    new-instance v0, Landroid/content/Intent;

    .line 39
    .line 40
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 41
    .line 42
    .line 43
    const-string v3, "androidx.activity.result.contract.action.INTENT_SENDER_REQUEST"

    .line 44
    .line 45
    invoke-virtual {v0, v3}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    const-string v3, "androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION"

    .line 50
    .line 51
    invoke-virtual {v0, v3, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    const/4 v2, 0x0

    .line 56
    iget v3, p0, Lb/m;->e:I

    .line 57
    .line 58
    invoke-virtual {v1, v3, v2, v0}, Le/k;->a(IILandroid/content/Intent;)Z

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    nop

    .line 63
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
