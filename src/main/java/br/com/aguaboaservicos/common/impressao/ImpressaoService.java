package br.com.aguaboaservicos.common.impressao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.awt.print.Printable;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintWriter;

@Service
public class ImpressaoService {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @Async
    public void imprimir(Printable printable) {
        try {
            byte[] content = this.renderPrintableToPdf(printable);

            this.messagingTemplate.convertAndSend(content);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    private byte[] renderPrintableToPdf(Printable printable) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();

        PrintWriter writer = new PrintWriter(byteArrayOutputStream);

        writer.println(printable);

        writer.flush();

        return byteArrayOutputStream.toByteArray();
    }
}
