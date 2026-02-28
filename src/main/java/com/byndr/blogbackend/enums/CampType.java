package com.byndr.blogbackend.enums;

public enum CampType {
    OZ_FARKINDALIK("Öz Farkındalık Kampı"),
    ILK_ADIM("İlk Adım Kampı"),
    ZAMAN_YONETIMI("Zaman Yönetimi Kampı"),
    IRADE_KAMPI_V2("V2 İrade Kampı");

    private final String displayName;

    CampType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
