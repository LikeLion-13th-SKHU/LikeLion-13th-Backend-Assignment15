package com.likelion.likelionmail.mail.api;

import com.likelion.likelionmail.mail.application.MailService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MailScheduler {

    private final MailService mailService;
    private boolean alreadySent = false;

    @Scheduled(initialDelay = 60_000, fixedDelay = 60_000)
    public void sendMailAfterOneMinute() {

        if (alreadySent) return;

        System.out.println("실행! 메일 전송 시도중입니다...");
        mailService.sendTestMail("minug725@naver.com");

        alreadySent = true;
        System.out.println("메일 1회 발송 완료!");
    }
}
