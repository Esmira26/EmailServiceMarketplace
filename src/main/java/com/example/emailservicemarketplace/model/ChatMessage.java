package com.example.emailservicemarketplace.model;


public class ChatMessage {

    private String sender;
    private String content;

    public ChatMessage(String sender, String content) {
        this.sender = sender;
        this.content = content;
    }

    public ChatMessage(){

    }

    public String getSender(){
        return sender;
    }

    public String getContent(){
        return content;
    }

    public void setSender(String sender){
        this.sender = sender;
    }

    public void setContent(String content){
        this.content = content;
    }
}
