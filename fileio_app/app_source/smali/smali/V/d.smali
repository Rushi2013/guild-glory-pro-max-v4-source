.class public final LV/d;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:LD1/p;


# direct methods
.method public constructor <init>(LA/Z;LV/f;LD1/p;)V
    .locals 0

    const/4 p1, 0x0

    iput p1, p0, LV/d;->e:I

    .line 1
    iput-object p3, p0, LV/d;->f:LD1/p;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method

.method public constructor <init>(LD1/p;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LV/d;->e:I

    .line 2
    iput-object p1, p0, LV/d;->f:LD1/p;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, LV/d;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lk0/m;

    .line 7
    .line 8
    iget-boolean p1, p1, Lk0/m;->r:Z

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    iget-object p1, p0, LV/d;->f:LD1/p;

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput-boolean v0, p1, LD1/p;->d:Z

    .line 16
    .line 17
    sget-object p1, Lq0/o0;->f:Lq0/o0;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    sget-object p1, Lq0/o0;->d:Lq0/o0;

    .line 21
    .line 22
    :goto_0
    return-object p1

    .line 23
    :pswitch_0
    check-cast p1, LV/f;

    .line 24
    .line 25
    iget-boolean p1, p1, LS/p;->p:Z

    .line 26
    .line 27
    if-nez p1, :cond_1

    .line 28
    .line 29
    sget-object p1, Lq0/o0;->e:Lq0/o0;

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    iget-object p1, p0, LV/d;->f:LD1/p;

    .line 33
    .line 34
    iget-boolean v0, p1, LD1/p;->d:Z

    .line 35
    .line 36
    iput-boolean v0, p1, LD1/p;->d:Z

    .line 37
    .line 38
    sget-object p1, Lq0/o0;->d:Lq0/o0;

    .line 39
    .line 40
    :goto_1
    return-object p1

    .line 41
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
