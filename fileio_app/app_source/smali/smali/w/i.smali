.class public final Lw/i;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lw/i;->e:I

    iput-object p2, p0, Lw/i;->f:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Lw/i;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iget-object v1, p0, Lw/i;->f:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, Lz/k;

    .line 10
    .line 11
    iput-object v0, v1, Lz/k;->B:Lz/i;

    .line 12
    .line 13
    invoke-static {v1}, Lq0/f;->o(Lq0/m0;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v1}, Lq0/f;->n(Lq0/w;)V

    .line 17
    .line 18
    .line 19
    invoke-static {v1}, Lq0/f;->m(Lq0/o;)V

    .line 20
    .line 21
    .line 22
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 23
    .line 24
    return-object v0

    .line 25
    :pswitch_0
    const/4 v0, 0x0

    .line 26
    iget-object v1, p0, Lw/i;->f:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v1, Lz/h;

    .line 29
    .line 30
    iput-object v0, v1, Lz/h;->F:Lz/f;

    .line 31
    .line 32
    invoke-static {v1}, Lq0/f;->o(Lq0/m0;)V

    .line 33
    .line 34
    .line 35
    invoke-static {v1}, Lq0/f;->n(Lq0/w;)V

    .line 36
    .line 37
    .line 38
    invoke-static {v1}, Lq0/f;->m(Lq0/o;)V

    .line 39
    .line 40
    .line 41
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 42
    .line 43
    return-object v0

    .line 44
    :pswitch_1
    new-instance v0, Landroid/view/inputmethod/BaseInputConnection;

    .line 45
    .line 46
    iget-object v1, p0, Lw/i;->f:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v1, Ly/y;

    .line 49
    .line 50
    iget-object v1, v1, Ly/y;->a:Landroid/view/View;

    .line 51
    .line 52
    const/4 v2, 0x0

    .line 53
    invoke-direct {v0, v1, v2}, Landroid/view/inputmethod/BaseInputConnection;-><init>(Landroid/view/View;Z)V

    .line 54
    .line 55
    .line 56
    return-object v0

    .line 57
    :pswitch_2
    iget-object v0, p0, Lw/i;->f:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v0, Ly/s;

    .line 60
    .line 61
    iget-object v0, v0, Ly/s;->e:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v0, Landroid/view/View;

    .line 64
    .line 65
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    const-string v1, "input_method"

    .line 70
    .line 71
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    const-string v1, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager"

    .line 76
    .line 77
    invoke-static {v0, v1}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    .line 81
    .line 82
    return-object v0

    .line 83
    :pswitch_3
    new-instance v0, Lw/n0;

    .line 84
    .line 85
    const/4 v1, 0x0

    .line 86
    iget-object v2, p0, Lw/i;->f:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v2, Lp/N;

    .line 89
    .line 90
    invoke-direct {v0, v2, v1}, Lw/n0;-><init>(Lp/N;F)V

    .line 91
    .line 92
    .line 93
    return-object v0

    .line 94
    :pswitch_4
    iget-object v0, p0, Lw/i;->f:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast v0, Lw/Q;

    .line 97
    .line 98
    invoke-virtual {v0}, Lw/Q;->d()Lw/p0;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    return-object v0

    .line 103
    :pswitch_5
    sget-object v0, Lo/l;->a:Lo/l;

    .line 104
    .line 105
    iget-object v1, p0, Lw/i;->f:Ljava/lang/Object;

    .line 106
    .line 107
    check-cast v1, Lo/o;

    .line 108
    .line 109
    iget-object v1, v1, Lo/o;->a:LG/j0;

    .line 110
    .line 111
    invoke-virtual {v1, v0}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 115
    .line 116
    return-object v0

    .line 117
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
