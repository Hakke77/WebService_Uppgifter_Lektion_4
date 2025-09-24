package com.abdilhakim.WebService_Uppgifter_Lektion_4.model;

public record CustomUser(

        int id,
        String username,
        String password,
        boolean isEnabled
) {
}
