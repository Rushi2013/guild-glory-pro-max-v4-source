.class public final LM1/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv1/h;


# instance fields
.field public final d:LD1/j;

.field public final e:Lv1/h;


# direct methods
.method public constructor <init>(Lv1/h;Lkotlin/jvm/functions/Function1;)V
    .locals 1

    .line 1
    const-string v0, "baseKey"

    .line 2
    .line 3
    invoke-static {p1, v0}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    check-cast p2, LD1/j;

    .line 10
    .line 11
    iput-object p2, p0, LM1/r;->d:LD1/j;

    .line 12
    .line 13
    instance-of p2, p1, LM1/r;

    .line 14
    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    check-cast p1, LM1/r;

    .line 18
    .line 19
    iget-object p1, p1, LM1/r;->e:Lv1/h;

    .line 20
    .line 21
    :cond_0
    iput-object p1, p0, LM1/r;->e:Lv1/h;

    .line 22
    .line 23
    return-void
.end method
