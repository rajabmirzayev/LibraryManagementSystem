package com.library.librarymanagementsystem.util.enums;

public enum ReservationStatus {
    PENDING, // TODO: istifadəçi sifariş edib, lakin kitabxana hələ təsdiqləməyib
    CONFIRMED, // TODO: reservasiya təsdiqlənib, kitab götürülməyə hazırdır
    CANCELLED,  // TODO: reservasiya ləğv edilib
    ACTIVE, // TODO: kitab artıq istifadəçidədir
    COMPLETED, // TODO: istifadəçi kitabı alıb, daha sonra qaytarıb. Reservasiya bitib
    OVERDUE, // TODO: istifadəçi kitabı alıb, vaxt keçib, lakin hələ də kitab qaytarılmayıb
    EXPIRED // TODO: reservasiya müddəti bitib, istifadəçi kitabı gəlib almayıb
}
