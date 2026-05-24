package com.example.pingseguro.service;

import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.InetAddress;
import java.util.regex.Pattern;

@Service
public class PingService {

    private static final Pattern IPV4_PATTERN = Pattern.compile(
            "^(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\."
                    + "(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\."
                    + "(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\."
                    + "(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)$"
    );

    public String hacerPing(String ip) {

        try {

            // Validación OWASP
            if (!IPV4_PATTERN.matcher(ip).matches()) {
                return "IP inválida";
            }

            InetAddress inetAddress = InetAddress.getByName(ip);

            if (inetAddress.isAnyLocalAddress()) {
                return "Dirección no permitida";
            }

            ProcessBuilder processBuilder =
                    new ProcessBuilder("ping", "-n", "4", ip);

            processBuilder.redirectErrorStream(true);

            Process process = processBuilder.start();

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getInputStream())
            );

            StringBuilder resultado = new StringBuilder();

            String linea;

            while ((linea = reader.readLine()) != null) {
                resultado.append(linea).append("\n");
            }

            process.waitFor();

            return resultado.toString();

        } catch (Exception e) {
            return "Error ejecutando ping";
        }
    }
}