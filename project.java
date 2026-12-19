package com.mycompany.mavenproject1;

import java.net.*;
import java.util.Enumeration;

public class NetworkInfo {

    public static void main(String[] args) {

        try {
            InetAddress localhost = InetAddress.getLocalHost();

            System.out.println("================================");
            System.out.println("       NETWORK INFORMATION");
            System.out.println("================================");

            System.out.println("Computer Name: "
                    + localhost.getHostName());

            System.out.println("IP Address: "
                    + localhost.getHostAddress());

            System.out.println("--------------------------------");

            Enumeration<NetworkInterface> interfaces =
                    NetworkInterface.getNetworkInterfaces();

            while (interfaces.hasMoreElements()) {

                NetworkInterface network =
                        interfaces.nextElement();

                System.out.println("Interface Name: "
                        + network.getName());

                System.out.println("Display Name: "
                        + network.getDisplayName());

                System.out.println("Status: "
                        + (network.isUp() ? "Active" : "Inactive"));

                byte[] mac = network.getHardwareAddress();

                if (mac != null) {

                    StringBuilder macAddress = new StringBuilder();

                    for (int i = 0; i < mac.length; i++) {

                        macAddress.append(
                                String.format("%02X", mac[i]));

                        if (i < mac.length - 1) {
                            macAddress.append("-");
                        }
                    }

                    System.out.println("MAC Address: " + macAddress);

                } else {
                    System.out.println("MAC Address: Not Available");
                }

                Enumeration<InetAddress> addresses =
                        network.getInetAddresses();

                while (addresses.hasMoreElements()) {

                    InetAddress address = addresses.nextElement();

                    System.out.println("IP Address: "
                            + address.getHostAddress());
                }

                System.out.println("--------------------------------");
            }

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}