package com.mycompany.serverdirectory1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

class Server {

    private String name;
    private String host;
    private int port;
    private String protocol;

    public Server(String name, String host,
                  int port, String protocol) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Server name cannot be empty!");
        }

        if (host == null || host.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Host cannot be empty!");
        }

        if (port < 1 || port > 65535) {
            throw new IllegalArgumentException(
                    "Invalid port number!");
        }

        if (protocol == null || protocol.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Protocol cannot be empty!");
        }

        this.name = name;
        this.host = host;
        this.port = port;
        this.protocol = protocol.toUpperCase();
    }

    public String getName() {
        return name;
    }

    public String getHost() {
        return host;
    }

    public int getPort() {
        return port;
    }

    public String getProtocol() {
        return protocol;
    }
    public void displayInfo() {

        System.out.println("----------------------------");
        System.out.println("Server Name : " + name);
        System.out.println("Host        : " + host);
        System.out.println("Port        : " + port);
        System.out.println("Protocol    : " + protocol);
    }
}

public class ServerDirectory1 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ArrayList<Server> servers = new ArrayList<>();

        HashMap<String, Server> serverMap = new HashMap<>();


        Server s1 = new Server(
                "WebServer", "192.168.1.10", 80, "HTTP");

        Server s2 = new Server(
                "SecureServer", "192.168.1.20", 443, "HTTPS");

        Server s3 = new Server(
                "MailServer", "192.168.1.30", 25, "SMTP");

        Server s4 = new Server(
                "FileServer", "192.168.1.40", 21, "FTP");

        Server s5 = new Server(
                "DNSServer", "192.168.1.50", 53, "DNS");


        servers.add(s1);
        servers.add(s2);
        servers.add(s3);
        servers.add(s4);
        servers.add(s5);


        for (Server server : servers) {
            serverMap.put(
                    server.getName().toLowerCase(), server);
        }


        while (true) {

            System.out.println("\n================================");
            System.out.println("       SERVER DIRECTORY");
            System.out.println("================================");

            System.out.println("1. Display All Servers");
            System.out.println("2. Search Server By Protocol");
            System.out.println("3. Search Server By Name");
            System.out.println("4. Exit");

            System.out.print("\nEnter your choice: ");

            int choice;

            try {
                choice = Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
                continue;
            }


            switch (choice) {
                case 1 -> {
                    System.out.println("\nALL REGISTERED SERVERS");

                    for (Server server : servers) {
                        server.displayInfo();
                    }
                }
                case 2 -> {
                    System.out.print(
                            "\nEnter Protocol (HTTP, HTTPS, FTP, DNS, SMTP): ");

                    String searchProtocol =
                            input.nextLine().trim();

                    boolean found = false;

                    for (Server server : servers) {

                        if (server.getProtocol()
                                .equalsIgnoreCase(searchProtocol)) {

                            System.out.println(
                                    "\nServer Found:");

                            server.displayInfo();

                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println(
                                "No Server Found With This Protocol!");
                    }
                }
                case 3 -> {
                    System.out.print(
                            "\nEnter Server Name: ");

                    String searchName =
                            input.nextLine().trim();

                    Server result = serverMap.get(
                            searchName.toLowerCase());

                    if (result != null) {

                        System.out.println(
                                "\nServer Found:");

                        result.displayInfo();

                    } else {

                        System.out.println(
                                "Server Not Found!");
                    }
                }
                case 4 -> {
                    System.out.println(
                            "\nThank You For Using Server Directory!");

                    input.close();
                    return;
                }


                default -> System.out.println(
                            "Invalid Choice! Try Again.");
            }

                    }
    }
}