package com.ikn.ums.register.utils;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import com.ikn.ums.register.exception.ErrorCodeMessages;
import com.ikn.ums.register.exception.InvalidEmailDetailsException;

import jakarta.mail.internet.MimeMessage;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class EmailUtility {

	@Autowired
	private JavaMailSender sender;

    public boolean sendMail(String to, String subject, String textBody, String[] cc, String[] bcc, MultipartFile file, boolean isHtml) {
        log.debug("Entering sendMail with single recipient.");
        return sendEmail(new String[] { to }, subject, textBody, cc, bcc, new MultipartFile[] { file }, isHtml);
    }

    public boolean sendMail(String to, String subject, String textBody, boolean isHtml) {
        log.debug("Entering sendMail with single recipient and no CC/BCC.");
        return sendEmail(new String[] { to }, subject, textBody, null, null, null, isHtml);
    }
  
    public boolean sendMail(String[] to, String subject, String textBody, String[] cc, String[] bcc, MultipartFile file, boolean isHtml) {
        log.debug("Entering sendMail with multiple recipients.");
        return sendEmail(to, subject, textBody, cc, bcc, new MultipartFile[] { file }, isHtml);
    }

    public boolean sendMail(String[] to, String subject, String textBody, boolean isHtml) {
        log.debug("Entering sendMail with multiple recipients and no CC/BCC.");
        return sendEmail(to, subject, textBody, null, null, null, isHtml);
    }

    private boolean sendEmail(String[] to, String subject, String textBody, String[] cc, String[] bcc, MultipartFile[] files, boolean isHtml) {
    	
        if (to == null || to.length == 0 || subject == null || subject.isEmpty() || textBody == null || textBody.isEmpty()) {
            log.warn("Invalid email details provided. Email not sent.");
            throw new InvalidEmailDetailsException(ErrorCodeMessages.INVALID_EMAIL_DETAILS_EXP_CODE, 
            		ErrorCodeMessages.INVALID_EMAIL_DETAILS_EXP_MSG);
        }

        MimeMessage message = sender.createMimeMessage();

        try {
            MimeMessageHelper helper = new MimeMessageHelper(message, files != null && files.length > 0);
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(textBody, isHtml);

            if (cc != null && cc.length > 0) {
                helper.setCc(cc);
            }
            if (bcc != null && bcc.length > 0) {
                helper.setBcc(bcc);
            }
            if (files != null) {
                for (MultipartFile file : files) {
                    if (file != null) {
                        helper.addAttachment(file.getOriginalFilename(), file);
                    }
                }
            }

            sender.send(message);
            log.info("Email sent successfully to: {}", String.join(", ", to));
            return true;

        } catch (Exception e) {
            handleEmailError(e);
            return false;
        }
    }

    private void handleEmailError(Exception e) {
        log.error("Error while sending email: {}", e.getMessage(), e);
    }

/*
 * Commenting below code to have the proper implementation. The below code is working sucessfully, but just refactoring code and above all methods written.
	
	public boolean sendMail(String to, String subject, String textBody, String[] cc, String[] bcc, MultipartFile file,
			boolean isHtml) {
		
		log.info("EmailUtility.sendMail()-1 entered.... ");

		boolean flag = false;
		MimeMessage message = sender.createMimeMessage();

		try {
			MimeMessageHelper helper = new MimeMessageHelper(message, file != null ? true : false);
			helper.setTo(to);
			helper.setSubject(subject);
			// helper.setText(textBody);
			helper.setText(textBody, isHtml);
			if (cc != null) {
				helper.setCc(cc);
			}
			if (bcc != null) {
				helper.setBcc(bcc);
			}
			if (file != null) {
				helper.addAttachment(file.getOriginalFilename(), file);
			}
			sender.send(message);
			flag = true;
		} catch (Exception e) {
			// TODO: handle exception
			flag = false;
			e.printStackTrace();
			log.info(e.getMessage());
		}
		return flag;

	}

	public boolean sendMail(String to, String subject, String textBody, boolean isHtml) {
		log.info("EmailUtility.sendMail()-2 entered.... ");
		return sendMail(to, subject, textBody, null, null, null, isHtml);
	}

	public boolean sendMail(String[] to, String subject, String textBody, String[] cc, String[] bcc, MultipartFile file,
			boolean isHtml) {
		log.info("EmailUtility.sendMail()-3 entered.... ");
		boolean flag = false;
		MimeMessage message = sender.createMimeMessage();

		try {
			MimeMessageHelper helper = new MimeMessageHelper(message, file != null ? true : false);
			helper.setTo(to);
			helper.setSubject(subject);
			// helper.setText(textBody);
			helper.setText(textBody, isHtml);
			if (cc != null) {
				helper.setCc(cc);
			}
			if (bcc != null) {
				helper.setBcc(bcc);
			}
			if (file != null) {
				helper.addAttachment(file.getOriginalFilename(), file);
			}
			sender.send(message);
			flag = true;
		} catch (Exception e) {
			// TODO: handle exception
			flag = false;
			e.printStackTrace();
		}
		return flag;

	}

	public boolean sendMail(String[] to, String subject, String textBody, boolean isHtml) {
		log.info("EmailUtility.sendMail()-4 entered.... ");
		return sendMail(to, subject, textBody, null, null, null, isHtml);
	}
*/
	
}
