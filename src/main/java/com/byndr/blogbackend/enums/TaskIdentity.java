package com.byndr.blogbackend.enums;

public enum TaskIdentity {

    ERKEN_KALK("Erken Kalk", ExecutionTime.MORNING, TaskType.CHECKBOX),
    GOKYUZU_FOTO("Gökyüzü Fotoğrafı Paylaş", ExecutionTime.MORNING, TaskType.PHOTO),
    DIS_FIRCALA_SABAH("Sabah Diş Fırçalama ve Su", ExecutionTime.MORNING, TaskType.CHECKBOX),
    YATAK_TOPLA("Yatağını Topla", ExecutionTime.MORNING, TaskType.PHOTO),
    MEDITASYON_SABAH("Sabah Meditasyonu", ExecutionTime.MORNING, TaskType.QUANTITY),
    SPOR("Spor Programı Uygula", ExecutionTime.MORNING, TaskType.CHECKBOX),

    KITAP_OKU("Kitap Oku", ExecutionTime.ANYTIME, TaskType.QUANTITY),
    CEVAPLA("Günün Sorusunu Cevapla", ExecutionTime.ANYTIME, TaskType.TEXT_INPUT),
    ICERIK_OZETI("İçerik Özetini Paylaş", ExecutionTime.ANYTIME, TaskType.TEXT_INPUT),
    NOT_OKUMA("Önceki Gün Notlarını Oku", ExecutionTime.ANYTIME, TaskType.CHECKBOX),
    IZLENECEK_VIDEO("Videoları İzle", ExecutionTime.ANYTIME, TaskType.LINK),

    TELEFON_SINIRI("Telefon Sınırı (Detoks)", ExecutionTime.ANYTIME, TaskType.QUANTITY),
    SEKER_DETOKSU("Şeker Detoksu", ExecutionTime.ANYTIME, TaskType.CHECKBOX),

    YEMEK_SINIRI("21:00 Sonrası Yemek Yememe", ExecutionTime.EVENING, TaskType.CHECKBOX),
    KAHVE_SINIRI("18:00 Sonrası Kahve İçmeme", ExecutionTime.EVENING, TaskType.CHECKBOX),
    MEDITASYON_AKSAM("Kapanış Meditasyonu", ExecutionTime.EVENING, TaskType.QUANTITY),
    GUNU_ALEVLE("Gününü Alevle!", ExecutionTime.EVENING, TaskType.CHECKBOX),
    VERI_GIRISI("Günün Verilerini Yaz", ExecutionTime.EVENING, TaskType.TEXT_INPUT),
    SUKRAN_NOTU("Müteşekkir Olduğun Şey", ExecutionTime.EVENING, TaskType.TEXT_INPUT),
    PLANLAMA("Ertesi Günü Planla", ExecutionTime.EVENING, TaskType.CHECKBOX),
    GUNLUK_TUTMA("Günlük Tut", ExecutionTime.EVENING, TaskType.TEXT_INPUT),
    DIS_FIRCALA_AKSAM("Gece Diş Fırçalama", ExecutionTime.EVENING, TaskType.CHECKBOX),

    // Yeni Kamp Görevleri
    GUNAYDIN_MESAJI("Günaydın Mesajı Gönder", ExecutionTime.MORNING, TaskType.CHECKBOX),
    SABAH_SAYFASI("Sabah Sayfası Yaz", ExecutionTime.MORNING, TaskType.TEXT_INPUT),
    DURMA_EGZERSIZI("Bir Şey Yapmadan Dur", ExecutionTime.ANYTIME, TaskType.QUANTITY),
    GUNUN_OZETI("Günün Özetini Çıkart", ExecutionTime.EVENING, TaskType.TEXT_INPUT),
    KRIZ_HAYAL_ET("Kriz Anını Hayal Et", ExecutionTime.ANYTIME, TaskType.CHECKBOX),
    RAPOR_DOLDUR("Günün Raporunu Doldur", ExecutionTime.EVENING, TaskType.CHECKBOX);

    public final String label;
    public final ExecutionTime time;
    public final TaskType type;

    TaskIdentity(String label, ExecutionTime time, TaskType type) {
        this.label = label;
        this.time = time;
        this.type = type;
    }
}

enum ExecutionTime {
    MORNING, ANYTIME, EVENING
}

enum TaskType {
    CHECKBOX, TEXT_INPUT, PHOTO, QUANTITY, LINK
}
