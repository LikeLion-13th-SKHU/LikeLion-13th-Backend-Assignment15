package com.likelion.likelionmail.mail.application;

import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class MailScheduled {
    private final MailService mailService;

    // 매일 오후 8시 0분 0초에 실행되도록 설정
    @Scheduled(cron = "0 0 20 * * *")
    public void sendDailyMail() throws MessagingException {

        mailService.sendHtmlMail("qpsllove@naver.com", "멋쟁이사자처럼 과제", "매일 오후 8시에 메일 전송");

        log.info("매일 오후 8시에 메일 전송");
    }
}