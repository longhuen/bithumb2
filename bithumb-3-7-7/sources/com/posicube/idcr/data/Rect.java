package com.posicube.idcr.data;

/* JADX INFO: loaded from: classes4.dex */
public class Rect {
    public Point lt;
    public Point rb;

    public Rect() {
        this.lt = new Point();
        this.rb = new Point();
    }

    public String toString() {
        return String.format("[%s, %s]", this.lt.toString(), this.rb.toString());
    }

    public Rect(float f7, float f8, float f9, float f10) {
        this.lt = new Point(f7, f8);
        this.rb = new Point(f9, f10);
    }
}
