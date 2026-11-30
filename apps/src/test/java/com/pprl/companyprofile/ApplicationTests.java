package com.pprl.companyprofile;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void contextLoads() {
    }

    @Test
    void publicHomePageReturnsOk() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("index"))
                .andExpect(model().attributeExists("metrics"))
                .andExpect(model().attributeExists("latestNews"))
                .andExpect(model().attributeExists("contactForm"));
    }

    @Test
    void unauthenticatedAdminAccessRedirectsToLogin() throws Exception {
        mockMvc.perform(get("/admin/dashboard"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrlPattern("**/admin/login"));
    }

    @Test
    void adminLoginPageReturnsOk() throws Exception {
        mockMvc.perform(get("/admin/login"))
                .andExpect(status().isOk())
                .andExpect(view().name("admin/login"));
    }

    @Test
    @WithMockUser(username = "admin", roles = {"ADMIN"})
    void authenticatedAdminCanAccessDashboard() throws Exception {
        mockMvc.perform(get("/admin/dashboard"))
                .andExpect(status().isOk())
                .andExpect(view().name("admin/dashboard"))
                .andExpect(model().attributeExists("totalNews"))
                .andExpect(model().attributeExists("metrics"));
    }

    @Test
    void newsDetailReturnsOk() throws Exception {
        mockMvc.perform(get("/news/1"))
                .andExpect(status().isOk())
                .andExpect(view().name("news-detail"))
                .andExpect(model().attributeExists("article"))
                .andExpect(model().attributeExists("recentNews"));
    }

    @Test
    void submitContactFormSavesInquiryAndRedirects() throws Exception {
        mockMvc.perform(post("/contact")
                        .with(csrf())
                        .param("fullName", "Budi Santoso")
                        .param("email", "budi@mitra.com")
                        .param("phone", "+628123456789")
                        .param("subject", "Kerjasama Vendor Hulu Migas")
                        .param("message", "Mohon informasi terkait pendaftaran vendor KKKS SKK Migas."))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/#contact"))
                .andExpect(flash().attributeExists("successMessage"));
    }
}
