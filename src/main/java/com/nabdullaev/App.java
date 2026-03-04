package com.nabdullaev;

public class App {
    public static void main(String[] args) {
        try {
            Config cfg = Config.parseArgs(args);
            DataProcessor dp = new DataProcessor(cfg);
            dp.process();
        } catch (IllegalArgumentException e) {
            System.err.println("Usage error: " + e.getMessage());
            System.err.println("Example: " + args);
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}