package com.erp.evolution.enums;

public enum ChannelEnum {

    ORDER("order"), PDV("pdv");

    private String channel;

    ChannelEnum(String channel) {
        this.channel = channel;
    }

    public String getChannel() {
        return channel;
    }

}
