package com.nabdullaev;

import java.util.ArrayList;
import java.util.List;

public class Config {
    public boolean append = false;
    public boolean shortStat = false;
    public boolean fullStat = false;
    public String outputDir = ".";
    public String prefix = "";

    public List<String> inputFiles = new ArrayList<>();

    public static Config parseArgs(String[] args) {
        Config cfg = new Config();
        int i = 0;
        while (i < args.length) {
            String arg = args[i];
            switch (arg) {
                case "-o":
                    i++;
                    if (i < args.length) cfg.outputDir = args[i];
                    break;
                case "-p":
                    i++;
                    if (i < args.length) cfg.prefix = args[i];
                    break;
                case "-a":
                    cfg.append = true;
                    break;
                case "-s":
                    cfg.shortStat = true;
                    break;
                case "-f":
                    cfg.fullStat = true;
                    break;
                default:
                    if (arg.startsWith("-")) {
                        throw new IllegalArgumentException("Unknown option: " + arg);
                    }
                    cfg.inputFiles.add(arg);
            }
            i++;
        }
        if (cfg.inputFiles.isEmpty()) {
            throw new IllegalArgumentException("No input files specified");
        }
        return cfg;
    }

}
