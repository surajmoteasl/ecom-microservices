package com.demo.producer.pojo;

public class RiderLocation {
	private String riderId;
	private double latitude;
	private double logitude;

	public RiderLocation(String riderId, double latitude, double logitude) {
		super();
		this.riderId = riderId;
		this.latitude = latitude;
		this.logitude = logitude;
	}

	public String getRiderId() {
		return riderId;
	}

	public void setRiderId(String riderId) {
		this.riderId = riderId;
	}

	public double getLatitude() {
		return latitude;
	}

	public void setLatitude(double latitude) {
		this.latitude = latitude;
	}

	public double getLogitude() {
		return logitude;
	}

	public void setLogitude(double logitude) {
		this.logitude = logitude;
	}

	@Override
	public String toString() {
		return "RiderLocation [riderId=" + riderId + ", latitude=" + latitude + ", logitude=" + logitude + "]";
	}

}
