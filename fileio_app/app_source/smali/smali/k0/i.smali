.class public final Lk0/i;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:I

.field public c:I


# direct methods
.method public constructor <init>(Ljava/util/List;Ly/s;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk0/i;->a:Ljava/lang/Object;

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    iget-object v1, p2, Ly/s;->f:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v1, Ly/s;

    .line 12
    .line 13
    iget-object v1, v1, Ly/s;->f:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v1, Landroid/view/MotionEvent;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-object v1, v0

    .line 19
    :goto_0
    const/4 v2, 0x0

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getButtonState()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    move v1, v2

    .line 28
    :goto_1
    iput v1, p0, Lk0/i;->b:I

    .line 29
    .line 30
    if-eqz p2, :cond_2

    .line 31
    .line 32
    iget-object v1, p2, Ly/s;->f:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v1, Ly/s;

    .line 35
    .line 36
    iget-object v1, v1, Ly/s;->f:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v1, Landroid/view/MotionEvent;

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_2
    move-object v1, v0

    .line 42
    :goto_2
    if-eqz v1, :cond_3

    .line 43
    .line 44
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getMetaState()I

    .line 45
    .line 46
    .line 47
    :cond_3
    if-eqz p2, :cond_4

    .line 48
    .line 49
    iget-object p2, p2, Ly/s;->f:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p2, Ly/s;

    .line 52
    .line 53
    iget-object p2, p2, Ly/s;->f:Ljava/lang/Object;

    .line 54
    .line 55
    move-object v0, p2

    .line 56
    check-cast v0, Landroid/view/MotionEvent;

    .line 57
    .line 58
    :cond_4
    const/4 p2, 0x1

    .line 59
    const/4 v1, 0x3

    .line 60
    const/4 v3, 0x2

    .line 61
    if-eqz v0, :cond_8

    .line 62
    .line 63
    invoke-virtual {v0}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    if-eqz p1, :cond_7

    .line 68
    .line 69
    if-eq p1, p2, :cond_6

    .line 70
    .line 71
    if-eq p1, v3, :cond_5

    .line 72
    .line 73
    packed-switch p1, :pswitch_data_0

    .line 74
    .line 75
    .line 76
    goto :goto_3

    .line 77
    :pswitch_0
    const/4 v2, 0x5

    .line 78
    goto :goto_3

    .line 79
    :pswitch_1
    const/4 v2, 0x4

    .line 80
    goto :goto_3

    .line 81
    :pswitch_2
    const/4 v2, 0x6

    .line 82
    goto :goto_3

    .line 83
    :cond_5
    :pswitch_3
    move v2, v1

    .line 84
    goto :goto_3

    .line 85
    :cond_6
    :pswitch_4
    move v2, v3

    .line 86
    goto :goto_3

    .line 87
    :cond_7
    :pswitch_5
    move v2, p2

    .line 88
    :goto_3
    move p2, v2

    .line 89
    goto :goto_5

    .line 90
    :cond_8
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    :goto_4
    if-ge v2, v0, :cond_b

    .line 95
    .line 96
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    check-cast v4, Lk0/s;

    .line 101
    .line 102
    invoke-static {v4}, Lk0/q;->c(Lk0/s;)Z

    .line 103
    .line 104
    .line 105
    move-result v5

    .line 106
    if-eqz v5, :cond_9

    .line 107
    .line 108
    move p2, v3

    .line 109
    goto :goto_5

    .line 110
    :cond_9
    invoke-static {v4}, Lk0/q;->a(Lk0/s;)Z

    .line 111
    .line 112
    .line 113
    move-result v4

    .line 114
    if-eqz v4, :cond_a

    .line 115
    .line 116
    goto :goto_5

    .line 117
    :cond_a
    add-int/lit8 v2, v2, 0x1

    .line 118
    .line 119
    goto :goto_4

    .line 120
    :cond_b
    move p2, v1

    .line 121
    :goto_5
    iput p2, p0, Lk0/i;->c:I

    .line 122
    .line 123
    return-void

    .line 124
    nop

    .line 125
    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
