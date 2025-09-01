package com.wipro.day9;

public class AppointmentMaker {
//	Fascade Pattern
	public void bookAppointment(String doctorName, String patientName,
					String appointmentDate) {		
		
		System.out.println("Checking doctor's ..availability");
		checkDoctorAvailability(doctorName,appointmentDate);
		
		System.out.println("Making the appointment");
		scheduleAppintment(doctorName,patientName,appointmentDate);
		
		System.out.println("Payment process started");
		processPayment(patientName);
		
		System.out.println("Reference ID :51467");		
	}
 
	private void processPayment(String patientName) {
		System.out.println("Payment Received");		
	}
 
	private void scheduleAppintment(String doctorName, String patientName, String appointmentDate) {
		System.out.println("Appointment Done");		
	}
 
	private void checkDoctorAvailability(String doctorName,String date) {
		System.out.println(doctorName+" is available");		
	}
 
}
