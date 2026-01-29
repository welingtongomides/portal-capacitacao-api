package br.gov.rj.pcapacitacao.service.utils;

import java.io.ByteArrayOutputStream;
import java.util.Base64;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;

public class GeradorQRCodeUtil {

	public static String gerarQRCodeBase64(String texto) throws Exception {
		QRCodeWriter qrCodeWriter = new QRCodeWriter();
		BitMatrix bitMatrix = qrCodeWriter.encode(texto, BarcodeFormat.QR_CODE, 200, 200);

		try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
			MatrixToImageWriter.writeToStream(bitMatrix, "PNG", outputStream);
			byte[] pngData = outputStream.toByteArray();
			return "data:image/png;base64," + Base64.getEncoder().encodeToString(pngData);
		}
	}

}
