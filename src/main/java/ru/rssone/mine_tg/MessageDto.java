package ru.rssone.mine_tg;

public class MessageDto {
    private String nameAuthor;
    private String sonameAuthor;
    private String message;

    public MessageDto() {
    }

    public MessageDto(String nameAuthor, String sonameAuthor, String message) {
        this.nameAuthor = nameAuthor;
        this.sonameAuthor = sonameAuthor;
        this.message = message;
    }

    public String getNameAuthor() {
        return nameAuthor;
    }

    public String getSonameAuthor() {
        return sonameAuthor;
    }

    public String getMessage() {
        return message;
    }

    public void setNameAuthor(String nameAuthor) {
        this.nameAuthor = nameAuthor;
    }

    public void setSonameAuthor(String sonameAuthor) {
        this.sonameAuthor = sonameAuthor;
    }

    public void setMessage(String message) {
        this.message = message;
    }


}
