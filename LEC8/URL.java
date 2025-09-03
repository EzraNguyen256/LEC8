package LEC8;

import java.util.Scanner;

public class URL {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a URL: ");
        String url = sc.nextLine();

        parseURL(url);
    }

    public static void parseURL(String url) {
        int protocolEnd = url.indexOf("://");
        String protocol = url.substring(0, protocolEnd);

        int domainStart = protocolEnd + 3; // skip "://"
        int pathStart = url.indexOf("/", domainStart);

        String domain;
        String path;

        if (pathStart != -1) {
            domain = url.substring(domainStart, pathStart);
            path = url.substring(pathStart);
        } else {
            domain = url.substring(domainStart);
            path = "/";
        }

        System.out.println("Protocol: " + protocol);
        System.out.println("Domain: " + domain);
        System.out.println("Path: " + path);
    }
}
