package com.mastering.concurrency.patterns.immutable_object;

public record GpsCoordinates(double latitude, double longitude) {

    public GpsCoordinates moveNorth(double amount) {
        return new GpsCoordinates(latitude + amount, longitude);
    }
}