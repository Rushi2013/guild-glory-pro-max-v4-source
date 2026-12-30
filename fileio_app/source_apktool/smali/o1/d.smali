.class public final synthetic Lo1/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Lq1/f;

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(LR1/d;Landroid/content/Context;Lq1/f;)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    iput v0, p0, Lo1/d;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lo1/d;->f:Ljava/lang/Object;

    iput-object p2, p0, Lo1/d;->g:Landroid/content/Context;

    iput-object p3, p0, Lo1/d;->e:Lq1/f;

    return-void
.end method

.method public synthetic constructor <init>(Lq1/f;Ljava/io/File;Landroid/content/Context;I)V
    .locals 0

    .line 2
    iput p4, p0, Lo1/d;->d:I

    iput-object p1, p0, Lo1/d;->e:Lq1/f;

    iput-object p2, p0, Lo1/d;->f:Ljava/lang/Object;

    iput-object p3, p0, Lo1/d;->g:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, Lo1/d;->d:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Landroid/net/Uri;

    .line 7
    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    new-instance v0, Lo1/Z;

    .line 12
    .line 13
    iget-object v1, p0, Lo1/d;->e:Lq1/f;

    .line 14
    .line 15
    iget-object v2, p0, Lo1/d;->g:Landroid/content/Context;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-direct {v0, v2, v1, p1, v3}, Lo1/Z;-><init>(Landroid/content/Context;Lq1/f;Landroid/net/Uri;Lv1/d;)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lo1/d;->f:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast p1, LR1/d;

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    const/4 v2, 0x3

    .line 27
    invoke-static {p1, v3, v1, v0, v2}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 28
    .line 29
    .line 30
    :goto_0
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 31
    .line 32
    return-object p1

    .line 33
    :pswitch_0
    check-cast p1, Ljava/lang/Boolean;

    .line 34
    .line 35
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_1

    .line 40
    .line 41
    iget-object p1, p0, Lo1/d;->e:Lq1/f;

    .line 42
    .line 43
    iget-object v0, p0, Lo1/d;->f:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v0, Ljava/io/File;

    .line 46
    .line 47
    invoke-virtual {p1, v0}, Lq1/f;->f(Ljava/io/File;)V

    .line 48
    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    const-string p1, "Storage permission is required to export."

    .line 52
    .line 53
    const/4 v0, 0x1

    .line 54
    iget-object v1, p0, Lo1/d;->g:Landroid/content/Context;

    .line 55
    .line 56
    invoke-static {v1, p1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 61
    .line 62
    .line 63
    :goto_1
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 64
    .line 65
    return-object p1

    .line 66
    :pswitch_1
    check-cast p1, Le/b;

    .line 67
    .line 68
    const-string v0, "it"

    .line 69
    .line 70
    invoke-static {p1, v0}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 74
    .line 75
    const/16 v0, 0x1e

    .line 76
    .line 77
    if-lt p1, v0, :cond_2

    .line 78
    .line 79
    invoke-static {}, LY0/P;->f()Z

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    if-eqz p1, :cond_2

    .line 84
    .line 85
    iget-object p1, p0, Lo1/d;->e:Lq1/f;

    .line 86
    .line 87
    iget-object v0, p0, Lo1/d;->f:Ljava/lang/Object;

    .line 88
    .line 89
    check-cast v0, Ljava/io/File;

    .line 90
    .line 91
    invoke-virtual {p1, v0}, Lq1/f;->f(Ljava/io/File;)V

    .line 92
    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_2
    const/4 p1, 0x1

    .line 96
    iget-object v0, p0, Lo1/d;->g:Landroid/content/Context;

    .line 97
    .line 98
    const-string v1, "Storage permission is required to export."

    .line 99
    .line 100
    invoke-static {v0, v1, p1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 105
    .line 106
    .line 107
    :goto_2
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 108
    .line 109
    return-object p1

    .line 110
    nop

    .line 111
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
