package com.example.vlog_app;

// Vlogクラス
public class Vlog {
    // フィールド
    private final Long id;
    private final String title;
    private final String notes;

    // コンストラクタ
    public Vlog (Long id, String title, String notes) {
        this.id = id;
        this.title = title;
        this.notes = notes;
    }

    // getter）現在のid受け取るgetIDメソッド
    public Long getId() {
        return id;
    }

    // getter）現在のtitle受け取るgetTitleメソッド
    public String getTitle() {
        return title;
    }

    // getter）現在のnotes受け取るgetNotesメソッド
    public String getNotes() {
        return notes;
    }
}