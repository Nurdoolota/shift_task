package com.nabdullaev;


import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Paths;

public class DataProcessor {
        private final Config cfg;
        private final Stats stats = new Stats();

        private boolean integersWritten = false;
        private boolean floatsWritten = false;
        private boolean stringsWritten = false;

        public DataProcessor(Config cfg) {
            this.cfg = cfg;
        }

        public void process() throws IOException {
            // сначала обходим все файлы и считаем, что есть
            for (String file : cfg.inputFiles) {
                processFile(file);
            }

            // выводим статистику
            stats.print(cfg.shortStat, cfg.fullStat);
        }

        private void processFile(String fileName) throws IOException {
            try (BufferedReader r = Files.newBufferedReader(Paths.get(fileName))) {
                String line;
                while ((line = r.readLine()) != null) {
                    line = line.trim();
                    if (line.isEmpty()) continue;

                    if (mightBeInteger(line)) {
                        long n = Long.parseLong(line);
                        writeIntegers(n);
                        stats.recordInt(n);
                    } else if (mightBeDouble(line)) {
                        double d = Double.parseDouble(line);
                        writeFloats(d);
                        stats.recordFloat(d);
                    } else {
                        writeStrings(line);
                        stats.recordString(line);
                    }
                }
            } catch (IOException e) {
                System.err.println("Error reading file " + fileName + ": " + e.getMessage());
            }
        }

        private boolean mightBeInteger(String s) {
            try {
                Long.parseLong(s);
                return true;
            } catch (NumberFormatException e) {
                return false;
            }
        }

        private boolean mightBeDouble(String s) {
            try {
                Double d = Double.parseDouble(s);
                return !Double.isNaN(d) && Double.isFinite(d);
            } catch (NumberFormatException e) {
                return false;
            }
        }

        private void writeIntegers(long n) throws IOException {
            ensureWritten("integers", integersWritten, () -> {
                integersWritten = true;
                try {
                    writeLine("integers.txt", String.valueOf(n));
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }

        private void writeFloats(double d) throws IOException {
            ensureWritten("floats", floatsWritten, () -> {
                floatsWritten = true;
                try {
                    writeLine("floats.txt", String.valueOf(d));
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }

        private void writeStrings(String s) throws IOException {
            ensureWritten("strings", stringsWritten, () -> {
                stringsWritten = true;
                try {
                    writeLine("strings.txt", s);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }

        private void ensureWritten(String type, boolean written, Runnable action) throws IOException {
            if (!written) {
                Files.createDirectories(Paths.get(cfg.outputDir));
            }
            action.run();
        }

        private void writeLine(String suffix, String line) throws IOException {
            String fileName = Paths.get(cfg.outputDir, cfg.prefix + suffix).toString();
            try (PrintWriter pw = (cfg.append ? new PrintWriter(new FileWriter(fileName, true)) :
                    new PrintWriter(new FileWriter(fileName, false)))) {
                pw.println(line);
            }
        }
    }
