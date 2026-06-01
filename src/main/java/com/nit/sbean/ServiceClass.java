package com.nit.sbean;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("serviceClass")
public class ServiceClass {

	@Value("${app.name}")
	private String name;
	@Value("${app.version}")
	private double version;
	@Value("${app.discription}")
	private String description;
	@Value("${app.author}")
	private String author;
	@Value("${app.contactEmail}")
	private String contactEmail;
	@Value("${app.maxUsers}")
	private int maxUsers;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getVersion() {
		return version;
	}

	public void setVersion(double version) {
		this.version = version;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public String getContactEmail() {
		return contactEmail;
	}

	public void setContactEmail(String contactEmail) {
		this.contactEmail = contactEmail;
	}

	public int getMaxUsers() {
		return maxUsers;
	}

	public void setMaxUsers(int maxUsers) {
		this.maxUsers = maxUsers;
	}

	public void PrintAppDetails() {
		System.out.println(" APP Details  name=" + name + ", version=" + version + ", description=" + description
				+ ", author=" + author + ", contactEmail=" + contactEmail + ", maxUsers=" + maxUsers);
	}

}
