package com.pprl.companyprofile.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ContactFormDto {

    @NotBlank(message = "Nama lengkap wajib diisi")
    @Size(min = 2, max = 100, message = "Nama harus antara 2 hingga 100 karakter")
    private String fullName;

    @NotBlank(message = "Alamat email wajib diisi")
    @Email(message = "Format email tidak valid")
    private String email;

    @Size(max = 30, message = "Nomor telepon maksimal 30 karakter")
    private String phone;

    @Size(max = 150, message = "Subjek maksimal 150 karakter")
    private String subject;

    @NotBlank(message = "Pesan wajib diisi")
    @Size(min = 10, max = 2000, message = "Pesan minimal 10 karakter")
    private String message;

    public ContactFormDto() {}

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
