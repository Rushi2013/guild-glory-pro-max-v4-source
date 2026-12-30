.class public final LD/v;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP1/f;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LD/v;->d:I

    iput-object p2, p0, LD/v;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Lv1/d;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget p2, p0, LD/v;->d:I

    .line 2
    .line 3
    packed-switch p2, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lr1/m;

    .line 7
    .line 8
    iget-object p1, p0, LD/v;->e:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p1, Ly/s;

    .line 11
    .line 12
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 13
    .line 14
    const/16 v0, 0x22

    .line 15
    .line 16
    if-lt p2, v0, :cond_0

    .line 17
    .line 18
    sget-object p2, Ly/h;->a:Ly/h;

    .line 19
    .line 20
    invoke-virtual {p1}, Ly/s;->t()Landroid/view/inputmethod/InputMethodManager;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iget-object p1, p1, Ly/s;->e:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast p1, Landroid/view/View;

    .line 27
    .line 28
    invoke-virtual {p2, v0, p1}, Ly/h;->a(Landroid/view/inputmethod/InputMethodManager;Landroid/view/View;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 32
    .line 33
    return-object p1

    .line 34
    :pswitch_0
    check-cast p1, Ljava/lang/Number;

    .line 35
    .line 36
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    iget-object p2, p0, LD/v;->e:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p2, Lr0/C0;

    .line 43
    .line 44
    iget-object p2, p2, Lr0/C0;->d:LG/f0;

    .line 45
    .line 46
    invoke-virtual {p2, p1}, LG/f0;->h(F)V

    .line 47
    .line 48
    .line 49
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 50
    .line 51
    return-object p1

    .line 52
    :pswitch_1
    check-cast p1, Lq/h;

    .line 53
    .line 54
    instance-of p2, p1, Lq/f;

    .line 55
    .line 56
    iget-object v0, p0, LD/v;->e:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v0, LQ/s;

    .line 59
    .line 60
    if-eqz p2, :cond_1

    .line 61
    .line 62
    invoke-virtual {v0, p1}, LQ/s;->add(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_1
    instance-of p2, p1, Lq/g;

    .line 67
    .line 68
    if-eqz p2, :cond_2

    .line 69
    .line 70
    check-cast p1, Lq/g;

    .line 71
    .line 72
    iget-object p1, p1, Lq/g;->a:Lq/f;

    .line 73
    .line 74
    invoke-virtual {v0, p1}, LQ/s;->remove(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_2
    instance-of p2, p1, Lq/d;

    .line 79
    .line 80
    if-eqz p2, :cond_3

    .line 81
    .line 82
    invoke-virtual {v0, p1}, LQ/s;->add(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_3
    instance-of p2, p1, Lq/e;

    .line 87
    .line 88
    if-eqz p2, :cond_4

    .line 89
    .line 90
    check-cast p1, Lq/e;

    .line 91
    .line 92
    iget-object p1, p1, Lq/e;->a:Lq/d;

    .line 93
    .line 94
    invoke-virtual {v0, p1}, LQ/s;->remove(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_4
    instance-of p2, p1, Lq/k;

    .line 99
    .line 100
    if-eqz p2, :cond_5

    .line 101
    .line 102
    invoke-virtual {v0, p1}, LQ/s;->add(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_5
    instance-of p2, p1, Lq/l;

    .line 107
    .line 108
    if-eqz p2, :cond_6

    .line 109
    .line 110
    check-cast p1, Lq/l;

    .line 111
    .line 112
    iget-object p1, p1, Lq/l;->a:Lq/k;

    .line 113
    .line 114
    invoke-virtual {v0, p1}, LQ/s;->remove(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_6
    instance-of p2, p1, Lq/j;

    .line 119
    .line 120
    if-eqz p2, :cond_7

    .line 121
    .line 122
    check-cast p1, Lq/j;

    .line 123
    .line 124
    iget-object p1, p1, Lq/j;->a:Lq/k;

    .line 125
    .line 126
    invoke-virtual {v0, p1}, LQ/s;->remove(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    :cond_7
    :goto_0
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 130
    .line 131
    return-object p1

    .line 132
    nop

    .line 133
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
