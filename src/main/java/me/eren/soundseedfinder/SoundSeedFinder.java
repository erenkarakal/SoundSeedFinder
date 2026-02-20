package me.eren.soundseedfinder;

import com.google.gson.*;

import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Random;

public class SoundSeedFinder {

    public static void main(String[] args) {
        Path path = Path.of("sounds.json");
        JsonObject output = new JsonObject();

        try (var reader = Files.newBufferedReader(path)) {
            JsonObject root = JsonParser.parseReader(reader).getAsJsonObject();
            for (String key : root.keySet()) {
                System.out.println(key);
                JsonObject outputSeeds = new JsonObject();

                JsonObject sound = root.get(key).getAsJsonObject();
                JsonArray sounds = sound.get("sounds").getAsJsonArray();

                int[] weights = new int[sounds.size()];

                // get weights
                for (int i = 0; i < sounds.size(); i++) {
                    if (sounds.get(i) instanceof JsonObject && sounds.get(i).getAsJsonObject().has("weight")) {
                        weights[i] = sounds.get(i).getAsJsonObject().get("weight").getAsInt();
                    } else {
                        weights[i] = 1;
                    }
                }

                // find seeds in second loop
                for (int i = 0; i < sounds.size(); i++) {
                    var element = sounds.get(i);

                    String name;
                    if (element.isJsonObject()) {
                        JsonObject obj = element.getAsJsonObject();
                        name = obj.get("name").getAsString();
                    } else {
                        name = element.getAsString();
                    }

                    outputSeeds.addProperty(name, findSeed(weights, i));
                }

                output.add(key, outputSeeds);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        // we are done
        Gson gson = new GsonBuilder()
                .setPrettyPrinting()
                .create();

        try (Writer writer = new FileWriter("output.json")) {
            gson.toJson(output, writer);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Finds a seed that matches targetIndex
     * @param weights The weights of the sounds
     * @param targetIndex Which sound we want
     * @return The seed we want
     */
    private static long findSeed(int[] weights, int targetIndex) {
        int totalWeight = 0;
        for (int weight : weights) {
            totalWeight += weight;
        }

        long foundSeed = -1;
        for (long seed = 0; seed < Integer.MAX_VALUE; seed++) {
            if (checkSeed(seed, weights, totalWeight, targetIndex)) {
                foundSeed = seed;
                break;
            }
        }

        return foundSeed;
    }

    /**
     * Checks if a seed is the one we want
     * @param seed The seed to check
     * @param weights Weights of the sounds
     * @param totalWeight Sum of weights
     * @param targetIndex The target sound
     * @return Whether this seed results in target sound
     */
    private static boolean checkSeed(long seed, int[] weights, int totalWeight, int targetIndex) {
        Random random = new Random(seed);
        int roll = random.nextInt(totalWeight);

        int cumulative = 0;
        for (int i = 0; i < weights.length; i++) {
            cumulative += weights[i];
            if (roll < cumulative) {
                return i == targetIndex;
            }
        }
        return false;
    }

}
