package edu.upc.dsa.elgolpe.models;

/** Un missatge de GET /forum (mateixos camps que ForumMessageTO del servidor). */
public class ForumMessage {
    private String message;
    private String user;
    private String date;

    public String getMessage() {
        return message;
    }

    public String getUser() {
        return user;
    }

    public String getDate() {
        return date;
    }
}
