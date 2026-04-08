package com.klef.jfsd.springboot.utils;

import org.springframework.stereotype.Component;

@Component
public class MailUtil {

    public String SendOTPMail(String email, String otp) {
        return "Mail feature disabled (OTP not sent)";
    }

    public String sendStudentMail(String email, String name, String sid) {
        return "Mail feature disabled";
    }

    public String sendFacultyMail(String email, String name, String fid) {
        return "Mail feature disabled";
    }

    public String sendSubmissionMail(String email, String name, String aname, String status) {
        return "Mail feature disabled";
    }

    public String sendSubmissionEvaluatedMail(String email, String name, String aname, String status) {
        return "Mail feature disabled";
    }

    public String sendPendingMail(String email, String name) {
        return "Mail feature disabled";
    }

    public String sendPasswordChangeMail(String email, String name, String time, String ip) {
        return "Mail feature disabled";
    }

    public String sendCourseMappingMail(String email, String name, String cname, String sem, String academicyear, String code) {
        return "Mail feature disabled";
    }
}